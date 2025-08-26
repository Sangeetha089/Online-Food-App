package com.tap.servlets;

import java.io.IOException;
import java.util.List;

import com.tap.dao.restaurantdao;
import com.tap.devps.restaurantdao_imp;
import com.tap.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ViewResturant extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        restaurantdao dao = new restaurantdao_imp();
        List<Restaurant> allRestaurants = dao.getAllRestaurants();

        // Store restaurants in request scope
        req.setAttribute("allRestaurant", allRestaurants);

        // Forward to JSP
        RequestDispatcher rd = req.getRequestDispatcher("/ViewAllRestaurant.jsp");
        rd.forward(req, resp);
    }
}
