package com.example.hotelreservation.service;

import com.example.hotelreservation.dao.UserDAO;
import com.example.hotelreservation.model.User;

public class UserService {

    private final UserDAO userDAO = new UserDAO();

    public User login(String username, String password) {
        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            return null;
        }
        return userDAO.validateUser(username, password);
    }
}