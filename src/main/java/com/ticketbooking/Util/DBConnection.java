package com.ticketbooking.Util;

// represents open db connection
import java.sql.Connection;
// creates a connection
import java.sql.DriverManager;
// handles db errors
import java.sql.SQLException;

public class DBConnection {


    private static final String URL = "jdbc:mysql://localhost:3306/ticket_booking_system_java";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Godisgood1216";

    // static here calls without creating object
    // returns a connection which will be used in repository
    public static Connection getConnection(){
        try{
            // DriverManager.getConnection()=> Asks jdbc driver => please connect me to DB
            // if successful returns a connection
            return DriverManager.getConnection(URL,USERNAME,PASSWORD);
            // if error will show error =? wrong pass,wrong url,db down etc
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error in connecting the Database",e);
        }
    }
}
