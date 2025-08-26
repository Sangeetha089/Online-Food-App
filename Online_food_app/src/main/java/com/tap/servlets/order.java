package com.tap.servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/order")
public class order extends HttpServlet {

    @Override
    public void init() throws ServletException {
        // Initialize global orders list in servlet context if not present
        if (getServletContext().getAttribute("orders") == null) {
            getServletContext().setAttribute("orders", new ArrayList<Map<String, Object>>());
            System.out.println("DEBUG init(): Created empty global orders list");
        }
    }

    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        HttpSession session = req.getSession(false);

        // Disable caching for POST responses
        resp.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        resp.setHeader("Pragma", "no-cache");
        resp.setDateHeader("Expires", 0);

        // Check if user is logged in
        if (session == null || session.getAttribute("username") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp?next=cart");
            return;
        }

        String username = (String) session.getAttribute("username");

        if ("place".equals(action)) {
            // Retrieve cart from session
            List<Map<String, Object>> cart = (List<Map<String, Object>>) session.getAttribute("cart");

            if (cart == null || cart.isEmpty()) {
                req.setAttribute("msg", "Cart is empty!");
                req.getRequestDispatcher("/cart.jsp").forward(req, resp);
                return;
            }

            // Create new order
            Map<String, Object> order = new HashMap<>();
            order.put("id", "o" + System.currentTimeMillis());
            order.put("user", username);
            order.put("items", new ArrayList<>(cart));

            double total = 0;
            for (Map<String, Object> it : cart) {
                total += ((Number) it.get("price")).doubleValue() * ((Number) it.get("qty")).intValue();
            }

            order.put("total", total);
            order.put("status", "Placed");
            order.put("date", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));

            // Save order globally
            List<Map<String, Object>> orders = (List<Map<String, Object>>) getServletContext().getAttribute("orders");
            orders.add(order);

            // Clear cart and redirect to order list page with timestamp to avoid caching
            cart.clear();
            resp.sendRedirect(req.getContextPath() + "/order?action=list&ts=" + System.currentTimeMillis());
        } else {
            resp.sendRedirect(req.getContextPath() + "/");
        }
    }

    @SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Disable caching for GET responses
        resp.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        resp.setHeader("Pragma", "no-cache");
        resp.setDateHeader("Expires", 0);

        String action = req.getParameter("action");
        HttpSession session = req.getSession(false);

        // Check login
        if (session == null || session.getAttribute("username") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp?next=orders");
            return;
        }

        String username = (String) session.getAttribute("username");
        List<Map<String, Object>> orders = (List<Map<String, Object>>) getServletContext().getAttribute("orders");

        if (orders == null) {
            orders = new ArrayList<>();
            getServletContext().setAttribute("orders", orders);
        }

        if ("list".equals(action) || action == null) {
            String showAll = req.getParameter("all");
            List<Map<String, Object>> displayOrders;

            if ("true".equals(showAll)) {
                displayOrders = orders;
                System.out.println("DEBUG doGet(): Showing ALL orders");
            } else {
                displayOrders = new ArrayList<>();
                for (Map<String, Object> o : orders) {
                    if (username.equals(o.get("user"))) {
                        displayOrders.add(o);
                    }
                }
                System.out.println("DEBUG doGet(): Showing MY orders for " + username);
            }

            req.setAttribute("orders", displayOrders);
            req.getRequestDispatcher("/order.jsp").forward(req, resp);
        } else {
            resp.sendRedirect(req.getContextPath() + "/");
        }
    }
}
