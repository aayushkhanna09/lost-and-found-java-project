package com.campus.lostfound.servlets;

import com.campus.lostfound.dao.ItemDAO;
import com.campus.lostfound.dao.impl.ItemDAOImpl;
import com.campus.lostfound.models.Item;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {

    private ItemDAO itemDAO = new ItemDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. Get the "keyword" from the search bar
        String keyword = request.getParameter("keyword");

        // 2. Search the database using the DAO
        List<Item> searchResults = itemDAO.searchItems(keyword);

        // 3. "Set" the results list as a variable for the JSP
        request.setAttribute("items", searchResults);
        request.setAttribute("keyword", keyword); // So we can show "Results for 'keyword'"

        // 4. "Forward" to a new JSP to show *only* the results
        request.getRequestDispatcher("search-results.jsp").forward(request, response);
    }
}