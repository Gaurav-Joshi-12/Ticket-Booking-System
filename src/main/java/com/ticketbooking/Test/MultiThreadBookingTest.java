package com.ticketbooking.Test;

import com.ticketbooking.Models.User;
import com.ticketbooking.Repository.UserRepository;
import com.ticketbooking.Service.BookingService;

public class MultiThreadBookingTest {

    public static void main(String[] args) {

        BookingService bookingService = new BookingService();
        UserRepository userRepository = new UserRepository();

        User user1 = userRepository.findUserById(5);
        User user2 = userRepository.findUserById(7);

        Runnable task1 = () -> {
            try {
                System.out.println("Thread-1 started");
                bookingService.bookSeat(user1, 3, 61);
                System.out.println("Thread-1 ✅ Booking SUCCESS");
            } catch (Exception e) {
                System.out.println("Thread-1 ❌ Booking FAILED: " + e.getMessage());
            }
        };

        Runnable task2 = () -> {
            try {
                System.out.println("Thread-2 started");
                bookingService.bookSeat(user2, 3, 61);
                System.out.println("Thread-2 ✅ Booking SUCCESS");
            } catch (Exception e) {
                System.out.println("Thread-2 ❌ Booking FAILED: " + e.getMessage());
            }
        };

        Thread t1 = new Thread(task1, "Booking-Thread-1");
        Thread t2 = new Thread(task2, "Booking-Thread-2");

        t1.start();
        t2.start();
    }
}
