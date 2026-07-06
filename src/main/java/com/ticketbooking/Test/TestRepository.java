package com.ticketbooking.Test;


import com.ticketbooking.Models.User;
import com.ticketbooking.Repository.EventRepository;
import com.ticketbooking.Repository.SeatRepository;
import com.ticketbooking.Repository.UserRepository;
import com.ticketbooking.Util.DBConnection;
import com.ticketbooking.Models.Event;
import com.ticketbooking.Models.Seat;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class TestRepository {
    public static void main(String[] args) {
        System.out.println("Repository testing started");

        // db connection testing
        try {
            Connection con = DBConnection.getConnection();
            System.out.println("Db connected "+ (con!=null));
        }
        catch (Exception e) {
           e.printStackTrace();
        }

        // repo testing
        EventRepository eventRepository = new EventRepository();
//        Event event = new Event();
//        event.setEventName("Test Concert");
//        event.setEventDate(LocalDateTime.now().plusDays(2));
//        event.setTotalSeats(5);
//
//        int eventId = eventRepository.addEvent(event);
//        System.out.println("Created Event Id" + eventId);


//        Event fetchedEvent = eventRepository.getEventById(eventId);
//        System.out.println(fetchedEvent.getEventName());

//        List<Event> allEvents = eventRepository.getAllEvent();
//        System.out.println(allEvents.toString());
//
//
//        boolean eventExists = eventRepository.doesEventExists(2);
//        System.out.println("2 event is "+eventExists);
//
        Event event = eventRepository.getEventById(3);
        int totalSeats = event.getTotalSeats();
        System.out.println(event);
//

        SeatRepository seatRepository = new SeatRepository();
        boolean isSeatCreatedForEvent = seatRepository.createSeatsForEvent(3);
        // creating seat at once then checking if it gives a sout if it is already created
        if(isSeatCreatedForEvent){
            List<Seat>  availableSeats = seatRepository.getAvailableSeatsByEvent(3);
            System.out.println("Available seats");
            for( Seat seat: availableSeats){
                System.out.println(seat);
            }
        }
        else{
            System.out.println("Not Created as it already exists");
        }

        UserRepository userRepository = new UserRepository();

        User user = userRepository.findUserById(3);
        System.out.println(user);









    }
}
