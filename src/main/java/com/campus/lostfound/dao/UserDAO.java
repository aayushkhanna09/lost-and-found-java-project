package com.campus.lostfound.dao;
import com.campus.lostfound.models.User;

public interface UserDAO {
    User login(String email, String password);
    void register(User user);
}