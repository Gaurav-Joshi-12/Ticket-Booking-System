package com.ticketbooking.Models;

import java.time.LocalDateTime;

public class BookingLog {

        private int logId;
        private Integer bookingId;   // can be NULL during ATTEMPT / LOCK_ACQUIRED
        private int userId;
        private int seatId;
        private String action;       // ATTEMPT / LOCK_ACQUIRED / SUCCESS / FAILED / CANCEL / REFUND
        private String message;
        private String threadName;

        private LocalDateTime logTime;



        public int getLogId() {
            return logId;
        }

        public void setLogId(int logId) {
            this.logId = logId;
        }

        public Integer getBookingId() {
            return bookingId;
        }

        public void setBookingId(Integer bookingId) {
            this.bookingId = bookingId;
        }

        public int getUserId() {
            return userId;
        }

        public void setUserId(int userId) {
            this.userId = userId;
        }

        public int getSeatId() {
            return seatId;
        }

        public void setSeatId(int seatId) {
            this.seatId = seatId;
        }

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public String getThreadName() {
            return threadName;
        }

        public void setThreadName(String threadName) {
            this.threadName = threadName;
        }

        public LocalDateTime getLogTime() {
            return logTime;
        }

        public void setLogTime(LocalDateTime logTime) {
            this.logTime = logTime;
        }


        @Override
        public String toString() {
            return "BookingLog{" +
                    "logId=" + logId +
                    ", bookingId=" + bookingId +
                    ", userId=" + userId +
                    ", seatId=" + seatId +
                    ", action='" + action + '\'' +
                    ", message='" + message + '\'' +
                    ", threadName='" + threadName + '\'' +
                    ", logTime=" + logTime +
                    '}';
        }
    }


