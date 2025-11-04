package com.campus.lostfound.servlets;

import com.campus.lostfound.dao.UserDAO;
import com.campus.lostfound.dao.impl.UserDAOImpl;
import com.campus.lostfound.models.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    
    private UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get all the data from the register.jsp form
        String studentId = request.getParameter("studentId");
        String email = request.getParameter("email");
        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");

        // Create a new User object with this data
        User newUser = new User(studentId, email, name, phone, password);

        // Save the new user to the database
        userDAO.register(newUser);

        // After registering, send them to the login page
        response.sendRedirect("login.jsp");
    }
}