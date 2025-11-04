package com.campus.lostfound.models;

import java.sql.Date; // Make sure to import java.sql.Date

public class Item {

    private int itemId;
    private int userId;
    private int categoryId;
    private String title;
    private String description;
    private String status; // Using String ("LOST" or "FOUND") for speed
    private String location;
    private Date dateLostFound; // Use java.sql.Date

    // Constructor for creating a new item to save to the DB
    public Item(int userId, int categoryId, String title, String description, String status, String location, Date dateLostFound) {
        this.userId = userId;
        this.categoryId = categoryId;
        this.title = title;
        this.description = description;
        this.status = status;
        this.location = location;
        this.dateLostFound = dateLostFound;
    }

    // Constructor for fetching an existing item from the DB
    public Item(int itemId, int userId, int categoryId, String title, String description, String status, String location, Date dateLostFound) {
        this.itemId = itemId;
        this.userId = userId;
        this.categoryId = categoryId;
        this.title = title;
        this.description = description;
        this.status = status;
        this.location = location;
        this.dateLostFound = dateLostFound;
    }

    // --- Getters and Setters ---

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Date getDateLostFound() {
        return dateLostFound;
    }

    public void setDateLostFound(Date dateLostFound) {
        this.dateLostFound = dateLostFound;
    }
}