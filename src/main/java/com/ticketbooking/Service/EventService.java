package com.ticketbooking.Service;

import com.ticketbooking.Models.Event;
import com.ticketbooking.Models.Seat;
import com.ticketbooking.Models.User;
import com.ticketbooking.Repository.EventRepository;
import com.ticketbooking.Repository.SeatRepository;

import java.util.List;

public class EventService {

    public final EventRepository eventRepository = new EventRepository();
    public final SeatRepository seatRepository = new SeatRepository();

    public final UserService userService = new UserService();


    public int addEvent(User user, Event event)
    {
        if(!userService.isUserActive(user)){
            throw new RuntimeException("Inactive User cannot add events");
        }

        if(!userService.isAdmin(user)){
            throw new RuntimeException("User is not admin so cannot add events");
        }

        // eventId mila mtlb event bna
        int eventId = eventRepository.addEvent(event);

        // jaise hi event bna seats bna
        seatRepository.createSeatsForEvent(eventId);

        // bne hue event ki event id return kr
        return eventId;
    }


    public Event getEventById(int eventId){
        Event event = eventRepository.getEventById(eventId);
        if(event!=null) return event;
        else{
            throw new RuntimeException("Invalid eventId");
        }
    }

    public int getTotalSeatsByEvent( int eventId){
        int totalSeats = eventRepository.getTotalSeatsByEventId(eventId);
        if(totalSeats>=0) return totalSeats;
        else{
            throw new RuntimeException("Cannot get Total Seats for eventId:"+eventId);
        }
    }

    public List<Event> getAllEvents(){
        return eventRepository.getAllEvent();

    }

    public boolean doesEventExists(int eventId){
        return eventRepository.doesEventExists(eventId);
    }

    public int countSeatsByEventId(int eventId){
        return seatRepository.countSeatsEventById(eventId);
    }

    public List<Seat>  getAvailableSeatsByEvent(int eventId){
        return seatRepository.getAvailableSeatsByEvent(eventId);
    }

    public Seat getSeatById(int seatId){
        return seatRepository.getSeatById(seatId);
    }

    public int getSeatIdByName(String seatName){ return seatRepository.getSeatIdByName(seatName);}

    public List<Seat> getAvailableSeatsByEventId(int eventId){
        return seatRepository.getAvailableSeatsByEvent(eventId);
    }
}
