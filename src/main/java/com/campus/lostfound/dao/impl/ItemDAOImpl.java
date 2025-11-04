package com.campus.lostfound.dao.impl;

import com.campus.lostfound.dao.ItemDAO;
import com.campus.lostfound.models.Item;
import com.campus.lostfound.utils.DBUtil;

import java.sql.Connection;
import java.sql.Date; // Make sure this is java.sql.Date
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ItemDAOImpl implements ItemDAO {

    @Override
    public void addItem(Item item) {
        String sql = "INSERT INTO items (user_id, category_id, title, description, status, location, date_lost_found) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, item.getUserId());
            ps.setInt(2, item.getCategoryId());
            ps.setString(3, item.getTitle());
            ps.setString(4, item.getDescription());
            ps.setString(5, item.getStatus()); // "LOST" or "FOUND"
            ps.setString(6, item.getLocation());
            ps.setDate(7, item.getDateLostFound()); // This is java.sql.Date

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Item> getAllItems() {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT * FROM items ORDER BY created_at DESC"; // Show newest first

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Loop through every row found in the database
            while (rs.next()) {
                // Read all the item's data
                int itemId = rs.getInt("item_id");
                int userId = rs.getInt("user_id");
                int categoryId = rs.getInt("category_id");
                String title = rs.getString("title");
                String description = rs.getString("description");
                String status = rs.getString("status");
                String location = rs.getString("location");
                Date dateLostFound = rs.getDate("date_lost_found");

                // Add a new Item object to our list
                items.add(new Item(itemId, userId, categoryId, title, description, status, location, dateLostFound));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Return the full list (it might be empty, that's okay)
        return items;
    }

    @Override
    public List<Item> searchItems(String keyword) {
        List<Item> items = new ArrayList<>();
        // SQL query that looks in title OR description for the keyword
        String sql = "SELECT * FROM items WHERE title LIKE ? OR description LIKE ? ORDER BY created_at DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // The '%' is a wildcard. It means "match anything"
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                // Same loop as before
                while (rs.next()) {
                    int itemId = rs.getInt("item_id");
                    int userId = rs.getInt("user_id");
                    int categoryId = rs.getInt("category_id");
                    String title = rs.getString("title");
                    String description = rs.getString("description");
                    String status = rs.getString("status");
                    String location = rs.getString("location");
                    Date dateLostFound = rs.getDate("date_lost_found");

                    items.add(new Item(itemId, userId, categoryId, title, description, status, location, dateLostFound));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return items;
    }

    @Override
    public void deleteItem(int itemId) {
        // This is for your Swing Admin Panel
        String sql = "DELETE FROM items WHERE item_id = ?";
        
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, itemId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}