package com.campus.lostfound.servlets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. Get the user's current session
        HttpSession session = request.getSession(false); // false = don't create one if it doesn't exist
        
        if (session != null) {
            // 2. Invalidate (destroy) the session
            session.invalidate();
        }
        
        // 3. Send the user back to the login page
        response.sendRedirect("login.jsp");
    }
}