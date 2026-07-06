package com.ticketbooking.Controller;

import com.ticketbooking.Models.*;
import com.ticketbooking.Service.BookingService;
import com.ticketbooking.Service.EventService;
import com.ticketbooking.Service.UserService;

import java.util.List;

public class AdminController {

    private final EventService eventService;
    private final UserService userService;
    private final BookingService bookingService;

    //  store admin ONCE
    private final User admin;

    // constructor make sures ki only admin kre kaam
    public AdminController(User admin) {

        this.userService = new UserService();
        this.eventService = new EventService();
        this.bookingService = new BookingService();

        // 🔒 ADMIN VALIDATION HAPPENS ONCE HERE
        if (admin == null || !userService.isAdmin(admin)) {
            throw new RuntimeException("Access Denied: User is not Admin");
        }

        this.admin = admin;
    }


    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }


    public int addEvent(Event event) {
        return eventService.addEvent(admin, event);
    }

    public List<Seat> getAvailableSeatsByEvent(int eventId) {
        return eventService.getAvailableSeatsByEvent(eventId);
    }

    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings(admin);
    }

    public List<BookingLog> getAllBookingLogs() {
        return bookingService.getAllBookingLogs(admin);
    }

    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
}
