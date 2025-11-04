package com.campus.lostfound.dao.impl;

import com.campus.lostfound.dao.UserDAO;
import com.campus.lostfound.models.User;
import com.campus.lostfound.utils.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAOImpl implements UserDAO {

    @Override
    public User login(String email, String password) {
        // SQL query to find a user with this email AND password
        String sql = "SELECT * FROM users WHERE email = ? AND password = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                // If a user is found, the 'rs.next()' will be true
                if (rs.next()) {
                    // Read all the user's data from the database
                    int userId = rs.getInt("user_id");
                    String studentId = rs.getString("student_id");
                    String name = rs.getString("name");
                    String phone = rs.getString("phone");
                    
                    // Create a new User object with that data
                    return new User(userId, studentId, email, name, phone, password);
                }
            }
        } catch (Exception e) {
            e.printStackTrace(); // Print any errors
        }
        
        // If no user was found, or an error happened, return null
        return null;
    }

    @Override
    public void register(User user) {
        // SQL query to insert a new user
        // We match the columns to the '?' placeholders
        String sql = "INSERT INTO users (student_id, email, name, phone, password) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Set the value for each '?' placeholder
            ps.setString(1, user.getStudentId());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getName());
            ps.setString(4, user.getPhone());
            ps.setString(5, user.getPassword());

            // Run the insert command
            ps.executeUpdate();
            
        } catch (Exception e) {
            e.printStackTrace(); // Print any errors
        }
    }
}