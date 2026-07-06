package com.ticketbooking.Repository;

import com.ticketbooking.Models.Event;
import com.ticketbooking.Util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class EventRepository {

    public Event getEventById(int id){
        String sql = "Select * from events where event_id = ?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setLong(1,id);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                Event event = new Event();
                event.setEventId(rs.getInt("event_id"));
                event.setEventName(rs.getString("event_name"));
                event.setTotalSeats(rs.getInt("total_seats"));
                event.setEventDate(rs.getTimestamp("event_date").toLocalDateTime());
                event.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

                return event;
            }
            else{
                return null;
            }
        }
        catch(SQLException e){

            throw new RuntimeException("Exception From Event ",e);
        }
    }

    public int getTotalSeatsByEventId(int eventId){

        String sql = "Select total_seats from events where event_id = ?";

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

    public int addEvent(Event event) {

        // event_id auto , event_name, event_date , total_seats , created_at auto

        // preparedStatement ps = con.preparedStatement(Query,Statement.RETURN_GENERATED_KEYS)

        // Statement.RETURN_GENERATED_KEYS=> tells jdbc to return any auto generated values like auto increment pk

        // it is fetched in result set as
        // ResultSet rs = ps.getGeneratedKeys();


        String sql = "Insert into events(event_name,event_date,total_seats) values (?,?,?) ";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
        ){
            ps.setString(1, event.getEventName());
            ps.setTimestamp(2,Timestamp.valueOf(event.getEventDate()));
            ps.setInt(3,event.getTotalSeats());

            int rowsAffected = ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if(rowsAffected!=0){
                System.out.println("Event Inserted Successfully");
            }
            else{
                System.out.println("Event Insertion Failed");
            }

            if(rs.next()){
                //Generated keys result set has only one column
                // returning event id
                return rs.getInt(1);
            }
            else{
                System.out.println("Event id not fetched");
                return -1;
            }


        }
        catch (SQLException e){
            throw  new RuntimeException("Exception from AddEvents",e);
        }

    }

    public List<Event> getAllEvent(){
        List<Event> eventList = new ArrayList<Event>();
        // event date ke hisab se list me sorted aeega
        String sql = "Select * from events order by event_date";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Event event = new Event();
                event.setEventId(rs.getInt("event_id"));
                event.setEventName(rs.getString("event_name"));
                event.setTotalSeats(rs.getInt("total_seats"));
                event.setEventDate(rs.getTimestamp("event_date").toLocalDateTime());
                event.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

                eventList.add(event);
            }
        }
        catch(SQLException e){
            System.out.println("Cannot fetch Events");
            throw  new RuntimeException("Exception from GetAllEvents",e);
        }

        return eventList;
    }


    public boolean doesEventExists(int eventId){
        String sql = "select * from events where event_id = ?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setInt(1,eventId);

          ResultSet rs = ps.executeQuery();

        // rs.next() → true → at least one row exists
        //rs.next() → false → no row found
          return rs.next();

        }
        catch (SQLException e) {
            throw new RuntimeException("Error from DoesEventExists",e);
        }
    }






}
