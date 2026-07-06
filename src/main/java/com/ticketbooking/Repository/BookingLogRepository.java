package com.ticketbooking.Repository;

import com.ticketbooking.Models.BookingLog;
import com.ticketbooking.Util.DBConnection;

import java.sql.*;
import java.util.*;

public class BookingLogRepository {

        // why integer => Db allows null and booking may not exist is seat attempted or lock acq
        public void insertLog(Connection con, Integer bookingId, int userId, int seatId, String action, String message) {

            String sql = """
                INSERT INTO booking_logs
                (booking_id, user_id, seat_id, action, message, thread_name)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                if (bookingId != null) {
                    ps.setInt(1, bookingId);
                } else {
                    ps.setNull(1, Types.INTEGER);
                }

                ps.setInt(2, userId);
                ps.setInt(3, seatId);
                ps.setString(4, action);
                ps.setString(5, message);
                // get current thread ka name
                ps.setString(6, Thread.currentThread().getName());

                ps.executeUpdate();

            } catch (SQLException e) {
                throw new RuntimeException("Error inserting booking log", e);
            }
        }


        public List<BookingLog> getLogsByBookingId(int bookingId) {

            List<BookingLog> logs = new ArrayList<>();
            String sql = "SELECT * FROM booking_logs WHERE booking_id = ? ORDER BY log_time";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, bookingId);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    logs.add(mapBookingLog(rs));
                }
                return logs;

            } catch (SQLException e) {
                throw new RuntimeException("Error fetching booking logs by bookingId:"+bookingId, e);
            }
        }


        private BookingLog mapBookingLog(ResultSet rs) throws SQLException {

            BookingLog log = new BookingLog();

            log.setLogId(rs.getInt("log_id"));
            log.setBookingId((Integer) rs.getObject("booking_id"));
            log.setUserId(rs.getInt("user_id"));
            log.setSeatId(rs.getInt("seat_id"));
            log.setAction(rs.getString("action"));
            log.setMessage(rs.getString("message"));
            log.setThreadName(rs.getString("thread_name"));
            log.setLogTime(rs.getTimestamp("log_time").toLocalDateTime());

            return log;
        }

    public List<BookingLog> getAllBookingLogs() {

        List<BookingLog> logs = new ArrayList<>();
        String sql = "SELECT * FROM booking_logs ORDER BY log_time";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {


            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                logs.add(mapBookingLog(rs));
            }
            return logs;

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching all booking logs by bookingId:", e);
        }
    }
    }


