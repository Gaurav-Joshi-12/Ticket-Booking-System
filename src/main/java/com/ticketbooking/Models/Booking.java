package com.ticketbooking.Models;

import java.time.LocalDateTime;

public class Booking {

    private int bookingId;
    private int userId;
    private int eventId;
    private int seatId;
    private String bookingStatus;   // CONFIRMED / FAILED / CANCELLED / REFUNDED
    private LocalDateTime bookingTime;


        public int getBookingId() {
            return bookingId;
        }

        public void setBookingId(int bookingId) {
            this.bookingId = bookingId;
        }

        public int getUserId() {
            return userId;
        }

        public void setUserId(int userId) {
            this.userId = userId;
        }

        public int getEventId() {
            return eventId;
        }

        public void setEventId(int eventId) {
            this.eventId = eventId;
        }

        public int getSeatId() {
            return seatId;
        }

        public void setSeatId(int seatId) {
            this.seatId = seatId;
        }

        public String getBookingStatus() {
            return bookingStatus;
        }

        public void setBookingStatus(String bookingStatus) {
            this.bookingStatus = bookingStatus;
        }

        public LocalDateTime getBookingTime() {
            return bookingTime;
        }

        public void setBookingTime(LocalDateTime bookingTime) {
            this.bookingTime = bookingTime;
        }


        @Override
        public String toString() {
            return "Booking{" +
                    "bookingId=" + bookingId +
                    ", userId=" + userId +
                    ", eventId=" + eventId +
                    ", seatId=" + seatId +
                    ", bookingStatus='" + bookingStatus + '\'' +
                    ", bookingTime=" + bookingTime +
                    '}';
        }
    }


