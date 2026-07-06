package com.ticketbooking.Test;

import com.ticketbooking.Repository.BookingLogRepository;
import com.ticketbooking.Repository.BookingRepository;
import com.ticketbooking.Util.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;

public class BookingRepoTest {

    // BOOKING REPO TEST
//    public static void main(String[] args) {
//        BookingRepository bookingRepository = new BookingRepository();
//        Connection con = null;
//
//        try{
//            con = DBConnection.getConnection();
//            con.setAutoCommit(false);
//            int userId = 1;
//            int eventId =3;
//            int seatId = 49;
//            int bookingId = bookingRepository.createBooking(con,userId,eventId,seatId,"CONFIRMED");
//            System.out.println("Booking created successfully");
//            System.out.println("Booking id :"+bookingId);
//
//            System.out.println(bookingRepository.getBookingById(bookingId));
//
//            con.rollback();
//
//            System.out.println("RolledBack test transaction");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        finally {
//            try {
//                if (con != null) {
//                    con.setAutoCommit(true);
//                    con.close();
//                }
//            } catch (Exception ignored) {}
//        }
//    }

    // BOOKING LOG REPO TEST

//    public static void main(String[] args) {
//
//        BookingLogRepository logRepository = new BookingLogRepository();
//        Connection con = null;
//
//        try {
//            con = DBConnection.getConnection();
//            con.setAutoCommit(false); // IMPORTANT for safe testing
//
//            int userId = 1;
//            int seatId = 49;
//
//            // Test ATTEMPT log (booking_id = null)
//            logRepository.insertLog(
//                    con,
//                    null,
//                    userId,
//                    seatId,
//                    "ATTEMPT",
//                    "Testing booking attempt log"
//            );
//
//            System.out.println("✅ ATTEMPT log inserted");
//
//            // Test SUCCESS log (with booking_id)
//            int bookingId = 1; // can be dummy or existing
//            logRepository.insertLog(
//                    con,
//                    bookingId,
//                    userId,
//                    seatId,
//                    "SUCCESS",
//                    "Testing booking success log"
//            );
//
//            System.out.println("✅ SUCCESS log inserted");
//
//            // rollback to keep DB clean
//            con.rollback();
//            System.out.println("🔁 Rolled back log test transaction");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        } finally {
//            try {
//                if (con != null) {
//                    con.setAutoCommit(true);
//                    con.close();
//                }
//            } catch (Exception ignored) {}
//        }
//    }


}
