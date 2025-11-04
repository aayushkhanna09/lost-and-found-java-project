package com.campus.lostfound.models;

public class User {

    private int userId;
    private String studentId;
    private String email;
    private String name;
    private String phone;
    private String password; // We are not hashing for speed

    // A constructor for when you register a new user (DB creates the ID)
    public User(String studentId, String email, String name, String phone, String password) {
        this.studentId = studentId;
        this.email = email;
        this.name = name;
        this.phone = phone;
        this.password = password;
    }

    // A constructor for when you fetch a user from the DB (includes the ID)
    public User(int userId, String studentId, String email, String name, String phone, String password) {
        this.userId = userId;
        this.studentId = studentId;
        this.email = email;
        this.name = name;
        this.phone = phone;
        this.password = password;
    }

    // --- Getters and Setters ---
    // Your DAO will use these to read and write data

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}