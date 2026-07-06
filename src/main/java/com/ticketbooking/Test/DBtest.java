package com.ticketbooking.Test;

import com.ticketbooking.Util.DBConnection;




import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBtest {
    public static void main(String[] args) {

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT DATABASE()")) {

            if (rs.next()) {
                System.out.println("Connected DB: " + rs.getString(1));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
