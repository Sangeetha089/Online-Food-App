package com.tap.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.menudao;
import com.tap.devps.menudao_impl;
import com.tap.model.cartItems;
import com.tap.model.menu;

@WebServlet("/cart")
public class cart extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processCart(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processCart(request, response);
    }

    private void processCart(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        // Read parameters safely
        String menuIdStr = request.getParameter("menuId");
        String itemName = request.getParameter("itemName");
        String priceStr = request.getParameter("price");
        String qtyStr = request.getParameter("quantity");
        String action = request.getParameter("action");
        String restaurantIdStr = request.getParameter("restaurantId");

        HttpSession session = request.getSession();
        List<cartItems> cart = (List<cartItems>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<>();
        }

        Integer restaurantId = null;

        // ✅ Handle restaurant ID and enforce same-restaurant rule
        if (restaurantIdStr != null && !restaurantIdStr.isEmpty()) {
            try {
                restaurantId = Integer.parseInt(restaurantIdStr);

                // Check if cart has items from a different restaurant
                Integer currentRestaurantId = (Integer) session.getAttribute("restaurantId");
                if (currentRestaurantId != null && !cart.isEmpty() && !currentRestaurantId.equals(restaurantId)) {
                    // Clear cart if different restaurant
                    cart.clear();
                }

                // Save restaurantId in session
                session.setAttribute("restaurantId", restaurantId);

                // Load menu list for this restaurant
                menudao dao = new menudao_impl();
                List<menu> menuList = dao.getAllMenus(restaurantId);
                session.setAttribute("restaurantMenu", menuList);

            } catch (NumberFormatException e) {
                // ignore invalid
            }
        } else {
            restaurantId = (Integer) session.getAttribute("restaurantId");
        }

        // ✅ Cart operations (add or decrease)
        if (menuIdStr != null && priceStr != null) {
            int menuId = Integer.parseInt(menuIdStr);
            int price = Integer.parseInt(priceStr);
            int quantity = (qtyStr != null) ? Integer.parseInt(qtyStr) : 1;

            if ("add".equals(action)) {
                boolean found = false;
                for (cartItems item : cart) {
                    if (item.getMenuID() == menuId) {
                        item.setQuantity(item.getQuantity() + 1);
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    cart.add(new cartItems(menuId, itemName, price, quantity));
                }
            } else if ("decrease".equals(action)) {
                cart.removeIf(item -> {
                    if (item.getMenuID() == menuId) {
                        item.setQuantity(item.getQuantity() - 1);
                        return item.getQuantity() <= 0;
                    }
                    return false;
                });
            }
        }

        // Save updated cart
        session.setAttribute("cart", cart);
        session.setAttribute("cartCount", cart.stream().mapToInt(cartItems::getQuantity).sum());
        
        // Redirect back to cart.jsp
        response.sendRedirect("cart.jsp");
    }
}