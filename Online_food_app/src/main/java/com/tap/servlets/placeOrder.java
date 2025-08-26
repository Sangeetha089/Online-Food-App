package com.tap.servlets;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import java.util.List;

import com.tap.model.cartItems;
import com.tap.util.DBconnection;

@WebServlet("/placeOrder")
public class placeOrder extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false); // don't create new session
        if (session == null || session.getAttribute("userId") == null) {
            // 🚨 Not logged in → go to login page
            response.sendRedirect("login.jsp");
            return;
        }

        List<cartItems> cart = (List<cartItems>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            response.getWriter().println("❌ Your cart is empty. Please add items before placing an order.");
            return;
        }

        String paymentMethod = request.getParameter("paymentMethod");
        String address = request.getParameter("address");
        String restaurantStr = request.getParameter("restaurantId");
        String totalStr = request.getParameter("totalAmount");

        if (restaurantStr == null || totalStr == null) {
            response.getWriter().println("❌ Missing required parameters. Please go back and try again.");
            return;
        }

        int restaurantId = Integer.parseInt(restaurantStr);
        double totalAmount = Double.parseDouble(totalStr);

        // ✅ Logged in user
        Integer userId = (Integer) session.getAttribute("userId");

        try (Connection con = DBconnection.getConnection()) {

            // Insert order
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO orders (userId, restaurantId, orderDate, totalAmount, status, paymentMode, address) " +
                "VALUES (?, ?, NOW(), ?, ?, ?, ?)",
                Statement.RETURN_GENERATED_KEYS
            );
            ps.setInt(1, userId);
            ps.setInt(2, restaurantId);
            ps.setDouble(3, totalAmount);
            ps.setString(4, "Pending");
            ps.setString(5, paymentMethod);
            ps.setString(6, address);
            ps.executeUpdate();

            // Get orderId
            ResultSet rs = ps.getGeneratedKeys();
            int orderId = 0;
            if (rs.next()) orderId = rs.getInt(1);

            // Insert order items
            PreparedStatement ps2 = con.prepareStatement(
                "INSERT INTO orderitem (orderId, menuId, quantity, totalPrice) VALUES (?, ?, ?, ?)"
            );
            for (cartItems item : cart) {
                ps2.setInt(1, orderId);
                ps2.setInt(2, item.getMenuID());
                ps2.setInt(3, item.getQuantity());
                ps2.setDouble(4, item.getPrice());
                ps2.addBatch();
            }
            ps2.executeBatch();

            // Clear cart + save orderId for confirmation
            session.removeAttribute("cart");
            session.setAttribute("lastOrderId", orderId);

            // ✅ Redirect to confirmation page
            response.sendRedirect("orderConfirm.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("❌ Error placing order: " + e.getMessage());
        }
    }
}
