package com.campus.lostfound.servlets;

import com.campus.lostfound.dao.ItemDAO;
import com.campus.lostfound.dao.impl.ItemDAOImpl;
import com.campus.lostfound.models.Item;
import com.campus.lostfound.models.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

@WebServlet("/items")
public class ItemServlet extends HttpServlet {
    
    private ItemDAO itemDAO = new ItemDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // This runs when you first visit the page
        
        // 1. Get all items from the database
        List<Item> items = itemDAO.getAllItems();
        
        // 2. "Set" the list of items as a variable for the JSP
        request.setAttribute("items", items);
        
        // 3. "Forward" the request (and the items) to index.jsp to be displayed
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // This runs when you submit a "report lost" or "report found" form
        
        // 1. Get the logged-in user from the session
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        // 2. If no user is logged in, kick them to the login page
        if (user == null) {
            response.sendRedirect("login.jsp");
            return; // Stop running the code
        }

        // 3. Get all the data from the form
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String location = request.getParameter("location");
        String status = request.getParameter("status"); // "LOST" or "FOUND"
        Date dateLostFound = Date.valueOf(request.getParameter("dateLostFound")); // Converts String to sql.Date
        
        // We get categoryId as a String, so we must parse it to an int
        int categoryId = Integer.parseInt(request.getParameter("categoryId"));
        
        // 4. Create a new Item object
        Item newItem = new Item(user.getUserId(), categoryId, title, description, status, location, dateLostFound);
        
        // 5. Save the new item to the database
        itemDAO.addItem(newItem);
        
        // 6. Redirect back to the main item list (which will refresh with the new item)
        response.sendRedirect("items");
    }
}