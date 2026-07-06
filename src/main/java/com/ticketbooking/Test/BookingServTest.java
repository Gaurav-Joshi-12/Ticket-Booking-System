package com.ticketbooking.Test;

import com.ticketbooking.Models.Booking;
import com.ticketbooking.Models.User;
import com.ticketbooking.Repository.UserRepository;
import com.ticketbooking.Service.BookingService;

public class BookingServTest {

            public static void main(String[] args) {

                BookingService bookingService = new BookingService();
                UserRepository userRepository = new UserRepository();

                // Fetch existing user
                User user = userRepository.findUserById(3);

                if (user == null) {
                    System.out.println("❌ User not found");
                    return;
                }

                try {
                    Booking booking = bookingService.bookSeat(
                            user,
                            3, // eventId
                            49  // seatId
                    );

                    System.out.println("✅ Booking successful!");
                    System.out.println(booking);

                } catch (Exception e) {
                    System.out.println("❌ Booking failed");
                    e.printStackTrace();
                }
            }
        }


