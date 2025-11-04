package com.campus.lostfound.utils;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
    // Use "root" and a blank password "" if you used XAMPP
    private static final String URL = "jdbc:mysql://localhost:3306/lostfound_db";
    private static final String USER = "root"; 
    private static final String PASS = ""; // Or your MySQL password

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}