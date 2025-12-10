package com.example.model;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class FileLogger extends Logger {

    @Override
    public void log(String msg) {
        
        System.out.println("File log: " + msg);

        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBConnection.getConnection();
            if (con != null) {
                ps = con.prepareStatement("INSERT INTO logs(message) VALUES(?)");
                ps.setString(1, msg);
                ps.executeUpdate();
            } else {
                System.err.println("DB connection is null - log not saved.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception ignored) {}
            try { if (con != null) con.close(); } catch (Exception ignored) {}
        }
    }
}
