package com.ticketbooking.Repository;

import com.ticketbooking.Models.Booking;
import com.ticketbooking.Models.User;
import com.ticketbooking.Util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingRepository {
    public int createBooking(Connection con, int userId, int eventId, int seatId , String bookingStatus){
        String sql = "Insert into Bookings(user_id,event_id,seat_id,booking_status) values(?,?,?,?)";
        try(PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);){
            ps.setInt(1,userId);
            ps.setInt(2,eventId);
            ps.setInt(3,seatId);
            ps.setString(4,bookingStatus);

            int rows = ps.executeUpdate();
            if(rows == 0){
                throw new RuntimeException("CreateBooking Failed , no rows affected");
            }
            ResultSet rs = ps.getGeneratedKeys();
                if(rs.next()){
                    return rs.getInt(1);
                }

            throw new RuntimeException("CreateBooking Failed no Id obtained ");


        } catch (SQLException e) {
            throw new RuntimeException("Exception from createBooking ",e);
        }
    }


    public void updateBookingStatus(Connection con, int bookingId ,String status){
        String sql = "Update bookings set booking_status = ? where booking_id = ?";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,status);
            ps.setInt(2,bookingId);
            // will return rows affected
             ps.executeUpdate();
//            if(rows == 0)   throw new RuntimeException("No booking found with id: "+bookingId);
        }
        catch (SQLException e){
            throw  new RuntimeException("Error from UpdateBookingStatus",e);
        }
    }

    public Booking getBookingById(int bookingId){
        String sql = "SELECT * FROM bookings WHERE booking_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, bookingId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapBooking(rs);
            }
            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching bookings by id:"+bookingId, e);
        }
    }

    public List<Booking> getBookingsByUser(int userId){
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings WHERE user_id = ? ";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                 bookings.add(mapBooking(rs));
            }
            return bookings;

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching bookings by user id:"+userId, e);
        }
    }

    private Booking mapBooking(ResultSet rs) throws SQLException {
        Booking booking = new Booking();

        booking.setBookingId(rs.getInt("booking_id"));
        booking.setUserId(rs.getInt("user_id"));
        booking.setEventId(rs.getInt("event_id"));
        booking.setSeatId(rs.getInt("seat_id"));
        booking.setBookingStatus(rs.getString("booking_status"));
        booking.setBookingTime(rs.getTimestamp("booking_time").toLocalDateTime());

        return booking;
    }

    public boolean isBookingOwnedByUser(int userId , int bookingId){
        String sql = "Select user_id from bookings where booking_id = ?";
        try(Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)){

            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                int id = rs.getInt(1);
                return id==userId;
            }

            return false;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public List<Booking> getAllBookings(){
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                bookings.add(mapBooking(rs));
            }
            return bookings;

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching bookings", e);
        }
    }




}
