package com.ticketbooking.Service;

import com.ticketbooking.Models.Booking;
import com.ticketbooking.Models.BookingLog;
import com.ticketbooking.Models.Seat;
import com.ticketbooking.Models.User;
import com.ticketbooking.Repository.BookingLogRepository;
import com.ticketbooking.Repository.BookingRepository;
import com.ticketbooking.Repository.SeatRepository;
import com.ticketbooking.Util.DBConnection;


import java.sql.Connection;

import java.util.List;


public class BookingService {

    private final UserService userService = new UserService();
    private final EventService eventService = new EventService();
    private final SeatRepository seatRepository = new SeatRepository();
    private final BookingRepository bookingRepository = new BookingRepository();
    private final BookingLogRepository bookingLogRepository = new BookingLogRepository();

    public Booking bookSeat(User user , int eventId , int seatId){
        if(!userService.isUserActive(user)){
            throw new RuntimeException("Inactive user cannot book seats");
        }

        // build new connection jo sab jgh use kr skte
        Connection con = null;

        try{
            // null for booking id = > it represents that booking id generate nhi bhi hui but still there was attempt to book for some event and seat by user
            // if booking confirm hojae toh we'll change that null to booking id

            if (!eventService.doesEventExists(eventId)) {
                throw new RuntimeException("Event does not exist");
            }



            // admin can only add seats not book
            if (userService.isAdmin(user)) {
                throw new RuntimeException("Admin cannot book seats");
            }

            // agar event hai toh hi connection bna
            con = DBConnection.getConnection();
            // sets auto commit of so we can perform transaction
            con.setAutoCommit(false);
            Seat seat = seatRepository.lockSeatById(con,seatId);
            bookingLogRepository.insertLog(con,null,user.getUserId(),seatId,"ATTEMPT"," User "+user.getUserName()+" attempting to book seat");

            // koi seat nhi mila
            if(seat == null)    throw new RuntimeException("Seat not found");
            if (seat.getEventId() != eventId) {
                throw new RuntimeException("Seat does not belong to this event");
            }





            // seat mila toh log rkhenge ki us seat ko lock kr
            bookingLogRepository.insertLog(con,null,user.getUserId(),seatId,"LOCK_ACQUIRED"," User "+user.getUserName()+"Seat Row Locked");

            // if not available matlab already booked hai
            if(!"AVAILABLE".equals(seat.getSeatStatus()))
                throw new RuntimeException("Seat already booked");

            // bookingid milgayi
            int bookingId = bookingRepository.createBooking(con, user.getUserId(), eventId,seatId,"CONFIRMED");

            // update seat status to confirm in seat wala table
            seatRepository.updateSeatStatus(con,seatId,"BOOKED");

            bookingLogRepository.insertLog(con,bookingId,user.getUserId(),seatId,"SUCCESS"," User "+user.getUserName()+"Seat Booked successfully");

            con.commit();

            return bookingRepository.getBookingById(bookingId);



        } catch (Exception e) {

            try{
                // failure hua hai toh rollback kr
                if(con!=null){
                    e.printStackTrace();
                    bookingLogRepository.insertLog(
                            con,
                            null,
                            user.getUserId(),
                            seatId,
                            "FAILED",
                            " User :"+user.getUserName()+" "+e.getMessage()
                    );
                    con.rollback();
                }

            } catch (Exception ignored) {

            }

            throw new RuntimeException("BOOKING FAILED: "+" User :"+user.getUserName()+" "+e.getMessage(),e);
        }finally {
            try{
                if(con!=null){
                    con.setAutoCommit(true);
                    con.close();
                }

            } catch (Exception ignored) {

            }
        }
    }

    public Booking getBookingById(int bookingId){
        return bookingRepository.getBookingById(bookingId);
    }

    public List<Booking> getBookingsByUserId(int userId){
        return bookingRepository.getBookingsByUser(userId);
    }

    public boolean isBookingOwnedByUser(int userId,int bookingId){
        return bookingRepository.isBookingOwnedByUser(userId,bookingId);
    }


    public void cancelBooking(@org.jetbrains.annotations.NotNull User user, int bookingId){

        // ADDED: Validate user active
        if (!userService.isUserActive(user)) {
            throw new RuntimeException("Inactive user cannot cancel booking");
        }

        // CHANGED: Admin check should be early (fail fast)
        if (userService.isAdmin(user)) {
            throw new RuntimeException("Admin cannot cancel bookings");
        }

        int userId = user.getUserId();

        // ADDED: Fetch booking ONCE (important for consistency)
        Booking booking = bookingRepository.getBookingById(bookingId);
        if (booking == null) {
            throw new RuntimeException("Booking not found");
        }

        // CHANGED: Ownership check using booking object
        if (booking.getUserId() != userId) {
            throw new RuntimeException("User does not own this booking");
        }

        // ADDED: Booking status validation (VERY IMPORTANT)
        if (!"CONFIRMED".equals(booking.getBookingStatus())) {
            throw new RuntimeException("Only CONFIRMED bookings can be cancelled");
        }

        int seatId = booking.getSeatId(); // CHANGED: seatId taken from booking once

        Connection con = null;

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false); // start transaction

            // ATTEMPT log
            bookingLogRepository.insertLog(
                    con,
                    bookingId,
                    user.getUserId(),
                    seatId,
                    "ATTEMPT",
                    "User " + user.getUserName() + " attempting to cancel booking"
            );

            // Lock seat row
            Seat seat = seatRepository.lockSeatById(con, seatId);

            if (seat == null) {
                throw new RuntimeException("Seat not found");
            }

            //  Seat-event consistency check
            if (seat.getEventId() != booking.getEventId()) {
                throw new RuntimeException("Seat does not belong to booking event");
            }

            // CHANGED: Correct seat status validation
            if (!"BOOKED".equals(seat.getSeatStatus())) {
                throw new RuntimeException("Seat is already available");
            }

            // Update booking
            bookingRepository.updateBookingStatus(con, bookingId, "CANCELLED");

            // Update seat
            seatRepository.updateSeatStatus(con, seatId, "AVAILABLE");

            // SUCCESS log
            bookingLogRepository.insertLog(
                    con,
                    bookingId,
                    user.getUserId(),
                    seatId,
                    "SUCCESS",
                    "User " + user.getUserName() + " cancelled booking successfully"
            );

            con.commit(); // commit transaction

        } catch (Exception e) {

            try {
                if (con != null && seatId>0) {
                    bookingLogRepository.insertLog(
                            con,
                            bookingId,
                            user.getUserId(),
                            seatId,
                            "FAILED",
                            "Cancellation failed: " + e.getMessage()
                    );
                    con.rollback(); // rollback on ANY failure
                }
            } catch (Exception ignored) {}

            throw new RuntimeException(
                    "CANCELLATION FAILED: User " + user.getUserName() + " - " + e.getMessage(),
                    e
            );

        } finally {
            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (Exception ignored) {}
        }
    }

    public boolean doesBookingExists(int bookingId){
        Booking booking = bookingRepository.getBookingById(bookingId);
        return booking != null;
    }

    public boolean isBookingCancellable(int bookingId){
        Booking booking = bookingRepository.getBookingById(bookingId);
        if (booking == null) return false;
        return "CONFIRMED".equals(booking.getBookingStatus());
    }


    public List<Booking> getAllBookings(User user){
        if(!userService.isAdmin(user)) throw new RuntimeException("Only Admin Can Access");
        else{
            return bookingRepository.getAllBookings();
        }
    }

    public List<BookingLog> getAllBookingLogs(User user){
        if(!userService.isUserActive(user)) throw new RuntimeException("Only Admin Can Access");
        else{
            return bookingLogRepository.getAllBookingLogs();
        }
    }






}
