package com.ticketbooking.TicketBookingCLI;

import com.ticketbooking.Models.*;
import com.ticketbooking.Repository.SeatRepository;
import com.ticketbooking.Service.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TicketBookingCLI {

    private static final Scanner sc = new Scanner(System.in);

    private static final UserService userService = new UserService();
    private static final EventService eventService = new EventService();
    private static final BookingService bookingService = new BookingService();

    public static void main(String[] args) {

        System.out.println("===== TICKET BOOKING SYSTEM =====");

        while (true) {
            User user = login();
            if (user == null) continue;

            if (userService.isAdmin(user)) {
                adminMenu(user);
            } else {
                userMenu(user);
            }
        }
    }

    // LOGIN
    private static User login() {

        System.out.print("\nUsername: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        try {
            User user = userService.authenticate(username, password);
            System.out.println("✅ Login Successful. Welcome " + user.getUserName());
            return user;
        } catch (Exception e) {
            System.out.println("❌ Login Failed: " + e.getMessage());
            return null;
        }
    }

    // ADMIN MENU
    private static void adminMenu(User admin) {

        while (true) {
            System.out.println("""
                    
                    ===== ADMIN MENU =====
                    1. Add Event
                    2. View All Events
                    3. View Seats of Event
                    4. View All Bookings
                    5. View Booking Logs
                    6. Simulate Multi-Thread Booking
                    7. Logout
                    """);

            int choice = readInt();

            try {
                switch (choice) {
                    case 1 -> addEvent(admin);
                    case 2 -> viewAllEvents();
                    case 3 -> viewSeatsOfEvent();
                    case 4 -> bookingService.getAllBookings(admin)
                            .forEach(System.out::println);
                    case 5 -> bookingService.getAllBookingLogs(admin)
                            .forEach(System.out::println);
                    case 6 -> simulateMultiThreadBooking();
                    case 7 -> { return; }
                    default -> System.out.println("❌ Invalid option");
                }
            } catch (Exception e) {
                System.out.println("❌ ERROR: " + e.getMessage());
            }
        }
    }

    // USER MENU
    private static void userMenu(User user) {

        while (true) {
            System.out.println("""
                    
                    ===== USER MENU =====
                    1. View All Events
                    2. View Available Seats
                    3. Book Seat
                    4. View My Bookings
                    5. Cancel Booking
                    6. Logout
                    """);

            int choice = readInt();

            try {
                switch (choice) {
                    case 1 -> viewAllEvents();
                    case 2 -> viewAvailableSeats();
                    case 3 -> bookSeat(user);
                    case 4 ->{
                        List<Booking> bookings =
                                bookingService.getBookingsByUserId(user.getUserId());

                        if (bookings.isEmpty()) {
                            System.out.println("ℹ️ The user has no booking");
                        } else {
                            bookings.forEach(System.out::println);
                        }

                    }
                    case 5 -> cancelBooking(user);
                    case 6 -> { return; }
                    default -> System.out.println("❌ Invalid option");
                }
            } catch (Exception e) {
                System.out.println("❌ ERROR: " + e.getMessage());
            }
        }
    }

    //  ADMIN FUNCTIONS
    private static void addEvent(User admin) {

        System.out.print("Event Name: ");
        String name = sc.nextLine();

        System.out.print("Event Date (yyyy-MM-dd HH:mm): ");
        String dateStr = sc.nextLine();

        System.out.print("Total Seats: ");
        int seats = readInt();

        Event event = new Event();
        event.setEventName(name);
        event.setEventDate(LocalDateTime.parse(
                dateStr,
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
        ));
        event.setTotalSeats(seats);

        int eventId = eventService.addEvent(admin, event);
        System.out.println("✅ Event created with ID: " + eventId);
    }

    private static void viewAllEvents() {
        eventService.getAllEvents().forEach(System.out::println);
    }

    private static void viewSeatsOfEvent() {

        System.out.print("Enter Event ID: ");
        int eventId = readInt();

        List<Seat> seats = eventService.getAvailableSeatsByEvent(eventId);
        seats.forEach(System.out::println);
    }

    //  USER FUNCTIONS
    private static void viewAvailableSeats() {

        System.out.print("Enter Event ID: ");
        int eventId = readInt();

        eventService.getAvailableSeatsByEvent(eventId)
                .forEach(System.out::println);
    }

    private static void bookSeat(User user) {


        viewAllEvents();
        System.out.print("Event ID: ");
        int eventId = readInt();
        List<Seat> seats = eventService.getAvailableSeatsByEvent(eventId);
        System.out.println(seats);

        System.out.print("Seat ID: ");
        int seatId = readInt();

        Booking booking = bookingService.bookSeat(user, eventId, seatId);
        System.out.println("✅ Booking Successful: " + booking);
    }

    private static void cancelBooking(User user) {

        System.out.print("Booking ID: ");
        int bookingId = readInt();

        bookingService.cancelBooking(user, bookingId);
        System.out.println("✅ Booking Cancelled");
    }

    // MULTI THREAD SIMULATION
    private static void simulateMultiThreadBooking() {

        viewAllEvents();
        System.out.print("Event ID: ");
        int eventId = readInt();
        viewAvailableSeatsByEventId(eventId);
        System.out.print("Seat ID (same seat for all): ");
        int seatId = readInt();

        System.out.print("Number of concurrent users: ");
        int threads = readInt();

        List<User> users = userService.getAllUsers();

        // ExecutorService manages a pool of reusable threads.
        // newFixedThreadPool(n) allows n tasks to run in parallel at a time.
        // Used to simulate multiple users performing actions concurrently.
        ExecutorService executor = Executors.newFixedThreadPool(threads);

        System.out.println("🚀 Starting concurrency simulation...");

        for (int i = 0; i < threads && i < users.size(); i++) {
            User user = users.get(i);

//            Take the task
//            Assign it to a free thread
//            Run it in parallel with others
//            Reuse the thread after completion
            executor.submit(() -> {
                try {
                    bookingService.bookSeat(user, eventId, seatId);
                    System.out.println("✅ SUCCESS → " + user.getUserName());
                } catch (Exception e) {
                    System.out.println("❌ FAILED → " + user.getUserName());
                }
            });
        }

        executor.shutdown();
    }

    // UTIL
    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Enter valid number: ");
            }
        }
    }

    public static void viewAvailableSeatsByEventId(int eventId){
        List<Seat> seats = eventService.getAvailableSeatsByEvent(eventId);
        if(seats.isEmpty()){
            throw new RuntimeException("No available seats for the event");
        }
        System.out.println(seats);
    }


}
