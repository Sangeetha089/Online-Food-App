package com.tap.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Map;

import com.tap.util.DBconnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class checkout extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("userId");
        Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");

        if (userId == null || cart == null || cart.isEmpty()) {
            response.sendRedirect("orderConfirm.jsp");
            return;
        }

        try (Connection con = DBconnection.getConnection()) {
            con.setAutoCommit(false);

            // Insert order
            PreparedStatement orderPs = con.prepareStatement(
                "INSERT INTO orders (userId, orderDate, status) VALUES (?, NOW(), 'PENDING')",
                Statement.RETURN_GENERATED_KEYS
            );
            orderPs.setInt(1, userId);
            orderPs.executeUpdate();

            ResultSet rs = orderPs.getGeneratedKeys();
            int orderId = 0;
            if (rs.next()) orderId = rs.getInt(1);

            // Insert items
            PreparedStatement itemPs = con.prepareStatement(
                "INSERT INTO orderitem (orderId, menuId, quantity) VALUES (?, ?, ?)"
            );

            for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
                itemPs.setInt(1, orderId);
                itemPs.setInt(2, entry.getKey());
                itemPs.setInt(3, entry.getValue());
                itemPs.addBatch();
            }
            itemPs.executeBatch();

            con.commit();

            // Clear cart + save orderId
            session.removeAttribute("cart");
            session.setAttribute("lastOrderId", orderId);

            // ✅ Redirect
            response.sendRedirect("orderConfirm.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("❌ Error placing order: " + e.getMessage());
        }
    }
}
