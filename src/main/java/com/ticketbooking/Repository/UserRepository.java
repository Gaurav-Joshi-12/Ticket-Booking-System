package com.ticketbooking.Repository;

import com.ticketbooking.Models.User;
import com.ticketbooking.Util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


//public class UserRepository {

    // we don't write below statement outside function as it will connection open forever;
    //  Connection con = DBConnection.getConnection();
    //eg: make a phone call to DB => we don't keep one phone call open forever
    // as we are implementing multithreading as well if multiple share one connection then problems are => a) Queries Mix Up b) Transaction break c) Data can be corrupted as it is concurrent system
    // resources can leak as well app can crash as well
    // soln=> write in try catch and then use connection inside

    // PreparedStatement An object used to safely execute parameterized SQL queries
    // prevents sql injection
    // uses setInt setString to set values and execute query

    // result set => represents the data returned by select query
    // rs.next()=> 1)moves to next row 2) tells whether that row exists
    // we execute methods like rs.getInt/String only if we find next row is present

//    public User findUserById(long id){
//
//        String sql = "Select * from users where user_id = ?";
//        try(Connection con = DBConnection.getConnection();
//            PreparedStatement ps = con.prepareStatement(sql)
//        ){
//            // ps.setInt(parameterIndex,Value)
//            // matlab agar query me i have 2 ? then (first)1 ?=> id (second)2=>name
//            ps.setLong(1,id);
//            ResultSet rs = ps.executeQuery();
//
//            if(rs.next()){
//
//                User user = new User();
//
//                user.setUserId(rs.getInt("user_id"));
//                user.setUserName(rs.getString("user_name"));
//                user.setActiveYn(rs.getInt("active_yn"));
//                user.setRole(rs.getString("role"));
//                user.setPassword(rs.getString("password"));
//                user.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
//                user.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
//
//                return user;
//
//            }
//
//            return null;
//        }
//        catch ( SQLException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//
//
//
//    // will return userId if correct logged in else -1
//    public User login(String userName, String password){
//        String sql = "Select password from users where user_name = ?";
//        try(Connection con = DBConnection.getConnection();
//            PreparedStatement ps = con.prepareStatement(sql)){
//            ps.setString(1,userName);
//            ResultSet rs = ps.executeQuery();
//            if(rs.next()){
//                int id = rs.getInt(1);
//                String pwd = rs.getString("password");
//                if(Objects.equals(pwd, password)){
//                    return findUserById(id);
//                }
//                return null;
//            }
//        }
//        catch (SQLException e){
//            throw new RuntimeException("Invalid User Login",e);
//        }
//        return null;
//    }


    public class UserRepository {

        public User findUserById(int id) {

            String sql = "SELECT * FROM users WHERE user_id = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    return mapUser(rs);
                }
                return null;

            } catch (SQLException e) {
                throw new RuntimeException("Error fetching user by id", e);
            }
        }

        public User login(String userName, String password) {

            String sql = "SELECT * FROM users WHERE user_name = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, userName);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    String dbPassword = rs.getString("password");

                    if (Objects.equals(dbPassword, password)) {
                        return mapUser(rs);
                    }
                }
                return null;

            } catch (SQLException e) {
                throw new RuntimeException("Login failed", e);
            }
        }

        // mapper to map and send back user instead of calling query twice
        private User mapUser(ResultSet rs) throws SQLException {
            User user = new User();
            user.setUserId(rs.getInt("user_id"));
            user.setUserName(rs.getString("user_name"));
            user.setRole(rs.getString("role"));
            user.setActiveYn(rs.getInt("active_yn"));
            user.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
            user.setUpdatedAt(rs.getTimestamp("updated_at").toLocalDateTime());
            return user;
        }

        public List<User> getAllUsers(){
            String sql = "SELECT * FROM users";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                List<User> userList = new ArrayList<>();
                ResultSet rs = ps.executeQuery();
                while(rs.next()) {
                    userList.add(mapUser(rs));
                }
                return userList;

            } catch (SQLException e) {
                throw new RuntimeException("Login failed", e);
            }
        }
    }

//}
