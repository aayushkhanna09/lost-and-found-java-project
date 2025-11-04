package com.campus.lostfound.servlets;

import com.campus.lostfound.dao.UserDAO;
import com.campus.lostfound.dao.impl.UserDAOImpl;
import com.campus.lostfound.models.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    
    // Create an instance of the DAO to talk to the database
    private UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get the email and password from the login.jsp form
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Try to log the user in
        User user = userDAO.login(email, password);

        if (user != null) {
            // SUCCESS! User was found.
            // Create a session and store the user's info in it.
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            
            // Send the user to the main item page
            response.sendRedirect("items");
        } else {
            // FAILED! No user found.
            // Send back to the login page with an error message
            request.setAttribute("error", "Invalid email or password.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}