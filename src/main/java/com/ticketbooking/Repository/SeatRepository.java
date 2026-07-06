package com.ticketbooking.Repository;

//One sentence:
//SeatRepository manages seat data and ensures that no two threads can book the same seat.
//It deals with:
    //seat creation
    //seat availability
    //seat locking
    //seat status update

//“SeatRepository uses row-level locking with SELECT FOR UPDATE to ensure that concurrent booking threads cannot book the same seat.”

// Methods to implement
// a)createSeatsForEvent(eventId,totalSeats)
// b)getAvailableSeatsByEvent(eventId)
// c)lockedSeatById(seatId) **most imp** multithreading block krn k liye
// d)updateSeatStatus(seatId,status)
// e) getSeatById(seatId)

import com.ticketbooking.Models.Seat;
import com.ticketbooking.Util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SeatRepository {

    public boolean createSeatsForEvent(int eventId){
       String sql = "Insert into seats (event_id,seat_number,seat_status) values (?,?,'AVAILABLE')";
       try(Connection con = DBConnection.getConnection();
           PreparedStatement ps = con.prepareStatement(sql)
       ){
           EventRepository eventRepository = new EventRepository();
           int totalSeats = eventRepository.getTotalSeatsByEventId(eventId);
           if(countSeatsEventById(eventId)>0)    return false;

           for(int i=0;i<totalSeats;i++){
                   String seatNo = "A"+(i+1);
                   ps.setInt(1,eventId);
                   ps.setString(2,seatNo);

                   // instead of redundantly inserting we use a batch
                   //ps.executeUpdate();
                   // ps.addBatch();
                   // then outside loop we execute it once so all insertions happen together
                   ps.addBatch();
           }
           ps.executeBatch();
           return true;


//           return true;
       }
       catch (SQLException e){
           throw new RuntimeException("Error from createSearForEvent",e);
       }



    }

    public int countSeatsEventById(int eventId){
        String sql = "Select count(*) from seats where event_id = ?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setInt(1,eventId);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                // will return count
                return rs.getInt(1);
            }
            return 0;
        }
        catch (SQLException e){
            throw new RuntimeException("Exception from countSeatsById",e);
        }

    }

    public List<Seat> getAvailableSeatsByEvent(int eventId){
        String sql = "select * from seats where event_id = ? and seat_status = 'AVAILABLE'";
        try(Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)){
            List <Seat> eventSeats = new ArrayList<>();
            ps.setInt(1,eventId);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Seat seat = new Seat();
                seat.setSeatId(rs.getInt("seat_id"));
                seat.setSeatNo(rs.getString("seat_number"));
                seat.setEventId(rs.getInt("event_id"));
                seat.setSeatStatus(rs.getString("seat_status"));
                seat.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

                eventSeats.add(seat);
            }
            return eventSeats;

        }
        catch (SQLException e){
           throw new RuntimeException("Error from getAvailableSeatsByEvent",e);
        }
    }


    // By default, every new JDBC Connection starts with auto-commit = ON.
    // Why connection is passed?=> because jab hume lock krna hoga toh service mese auto-commit = off krk bhejenge so lock stays for long time instead of miliseconds
    // if we create new connection lock lgega but for ms jiska koi mtlb nhi hai

    public Seat lockSeatById(Connection con ,int seatId){
        String sql = "select * from seats where seat_id = ? for update";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,seatId);
            ResultSet rs = ps.executeQuery();
            System.out.println("Trying to lock seat_id "+seatId);
            if(rs.next()){
                Seat seat = new Seat();
                seat.setSeatId(rs.getInt("seat_id"));
                seat.setSeatNo(rs.getString("seat_number"));
                seat.setEventId(rs.getInt("event_id"));
                seat.setSeatStatus(rs.getString("seat_status"));
                seat.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

                return seat;
            }

            return null;

        }
        catch (SQLException e){
            throw new RuntimeException("Error from lockSeatByID",e);
        }
    }

    // same implementation of lock as lockBySeatId;
    // upar wale me lock hogaya hai isme only we have to update the status jo service se pass hoga

    // what will happen here
    // Modifies the lockedROw
    // no other transaction can interfere
    // lock is still present and will be released only after con.commit or con.rollback

    public int updateSeatStatus(Connection con , int seatId, String status){
        String sql = "Update seats set seat_status = ? where seat_id = ?";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,status);
            ps.setInt(2,seatId);
            // will return rows affected
            return ps.executeUpdate();
        }
        catch (SQLException e){
            throw  new RuntimeException("Error from UpdateSeatStatus",e);
        }
    }

    public Seat getSeatById(int seatId){
        String sql = "Select * from seats where seat_id = ?";
        try(Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,seatId);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                Seat seat = new Seat();
                seat.setSeatId(rs.getInt("seat_id"));
                seat.setSeatNo(rs.getString("seat_number"));
                seat.setEventId(rs.getInt("event_id"));
                seat.setSeatStatus(rs.getString("seat_status"));
                seat.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

                return seat;
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching seat by seatId:"+seatId,e);
        }
    }

    public int getSeatIdByName(String seatName)  {
        String sql = "Select seat_id from seats where seat_number = ?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setString(1,seatName);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return rs.getInt(1);
            }
            return -1;
        } catch (Exception e) {
            throw new RuntimeException("Cannot fetch seatId from seats");
        }
    }



}
