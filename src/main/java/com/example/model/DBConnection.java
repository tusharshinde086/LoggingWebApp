package com.example.model;

import java.sql.Connection;
import java.sql.DriverManager;


public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/logger_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "root"; 

    public static Connection getConnection() {
        Connection con = null;
        try {
            // For MySQL 8+
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
