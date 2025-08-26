package com.tap.servlets;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.tap.model.Restaurant;
import com.tap.model.cartItems;
import com.tap.util.DBconnection;

@WebServlet("/login")
public class Login extends HttpServlet {

    // Handle GET request → Always show login page
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    // Handle POST request → Process login
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("username");
        String password = request.getParameter("password");

        try (Connection con = DBconnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "SELECT userId FROM user WHERE username = ? AND password = ?"
            );
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int userId = rs.getInt("userId");

                HttpSession session = request.getSession();
                session.setAttribute("userId", userId);
                session.setAttribute("username", email);

                // ✅ Check if cart exists and has items
                List<cartItems> cart = (List<cartItems>) session.getAttribute("cart");

                if (cart == null || cart.isEmpty()) {
                    // If cart is empty → show restaurants
                    PreparedStatement ps2 = con.prepareStatement("SELECT * FROM restaurant");
                    ResultSet rs2 = ps2.executeQuery();

                    List<Restaurant> allRestaurants = new ArrayList<>();
                    while (rs2.next()) {
                        Restaurant r = new Restaurant();
                        r.setRestaurantID(rs2.getInt("restaurantId"));
                        r.setName(rs2.getString("name"));
                        r.setCusineType(rs2.getString("cusineType"));
                        r.setEta(rs2.getString("eta"));
                        r.setRating(rs2.getInt("ratings"));
                        r.setImagePath(rs2.getString("imagePath"));
                        allRestaurants.add(r);
                    }

                    request.setAttribute("allRestaurant", allRestaurants);
                    request.getRequestDispatcher("ViewAllRestaurant.jsp").forward(request, response);

                } else {
                    // If cart has items → go to checkout
                    request.getRequestDispatcher("checkout.jsp").forward(request, response);
                }

            } else {
                request.setAttribute("error", "Invalid Username or password!");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("❌ Login error: " + e.getMessage());
        }
    }

    // ✅ Extra safety → If browser sends any unsupported method (like PUT/DELETE), redirect to login
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if ("GET".equalsIgnoreCase(request.getMethod())) {
            doGet(request, response);
        } else if ("POST".equalsIgnoreCase(request.getMethod())) {
            doPost(request, response);
        } else {
            // For unsupported methods → redirect safely
            response.sendRedirect(request.getContextPath() + "/login");
        }
    }
}
