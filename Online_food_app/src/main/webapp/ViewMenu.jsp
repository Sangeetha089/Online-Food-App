<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.tap.model.menu, com.tap.model.cartItems" %>
<%
    List<menu> menuList = (List<menu>) request.getAttribute("menu");
    List<cartItems> cart = (List<cartItems>) session.getAttribute("cart");

    // ✅ Assume restaurantId is passed from RestaurantList.jsp or controller
    Integer restaurantId = (Integer) request.getAttribute("restaurantId");
    if (restaurantId == null) {
        restaurantId = -1; // fallback if missing
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Menu</title>
    <style>
    /* Dark glitter neon theme */

    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background: #0d0d0d;
        color: #f5f5f5;
        margin: 0;
        padding: 0;
    }

    /* Container */
    .menu-container {
        display: flex;
        flex-wrap: wrap;
        gap: 25px;
        justify-content: center;
        padding: 30px;
        animation: fadeIn 1s ease-in; 
    }

    @keyframes fadeIn {
        from {opacity: 0; transform: translateY(15px);}
        to {opacity: 1; transform: translateY(0);}
    }

    /* Menu Card */
    .menu-card {
        width: 240px;
        background: linear-gradient(145deg, #1a1a1a, #000);
        border-radius: 16px;
        padding: 18px;
        text-align: center;
        box-shadow: 0 0 12px rgba(255,255,255,0.05),
                    0 0 20px rgba(255, 0, 150, 0.3);
        transition: all 0.4s ease;
        display: flex;
        flex-direction: column;
        justify-content: space-between;
        position: relative;
        overflow: hidden;
    }

    /* Subtle glitter shimmer overlay */
    .menu-card::before {
        content: "";
        position: absolute;
        top: -200%;
        left: -200%;
        width: 400%;
        height: 400%;
        background: 
            repeating-linear-gradient(
                45deg,
                rgba(255,255,255,0.05) 0,
                rgba(255,255,255,0.05) 2px,
                transparent 2px,
                transparent 4px
            );
        animation: shimmer 8s linear infinite;
        pointer-events: none;
    }

    @keyframes shimmer {
        0% { transform: translate(0,0);}
        100% { transform: translate(50%,50%);}
    }

    .menu-card:hover {
        transform: translateY(-10px) scale(1.05);
        box-shadow: 0 0 25px rgba(255, 20, 147, 0.7), 
                    0 0 50px rgba(0,153,255,0.6);
    }

    /* Image */
    .menu-image img {
        width: 100%;
        height: 160px;
        object-fit: cover;
        border-radius: 12px;
        border: 2px solid rgba(255,255,255,0.15);
        transition: transform 0.3s ease, box-shadow 0.3s;
        position: relative;
        z-index: 1;
    }
    .menu-card:hover img {
        transform: scale(1.07);
        box-shadow: 0 0 15px rgba(255,255,255,0.4);
    }

    /* Text */
    .menu-card h3 {
        margin-top: 12px;
        font-size: 1.3rem;
        color: #ffffff;
        font-weight: 600;
        text-shadow: 0 0 5px #ff00ff, 0 0 10px #00ffff;
        position: relative;
        z-index: 1;
    }
    .desc {
        font-size: 0.9rem;
        color: #cccccc;
        margin: 8px 0;
        min-height: 40px;
        position: relative;
        z-index: 1;
    }
    .price {
        font-size: 1.2rem;
        font-weight: bold;
        color: #ffcc00;
        margin: 8px 0 15px;
        text-shadow: 0 0 7px #ffcc00, 0 0 15px #ff6600;
        position: relative;
        z-index: 1;
    }

    /* Add button */
    .add-btn {
        background: linear-gradient(135deg, #ff00cc, #3333ff);
        color: white;
        font-weight: bold;
        padding: 10px 16px;
        border: none;
        border-radius: 25px;
        cursor: pointer;
        transition: all 0.3s ease;
        box-shadow: 0 0 15px rgba(255, 0, 200, 0.7),
                    0 0 25px rgba(0, 128, 255, 0.6);
        position: relative;
        z-index: 1;
    }
    .add-btn:hover {
        background: linear-gradient(135deg, #3333ff, #ff00cc);
        transform: translateY(-2px) scale(1.08);
        box-shadow: 0 0 20px rgba(0, 150, 255, 0.9),
                    0 0 35px rgba(255, 0, 200, 0.9);
    }

    /* Qty Controls */
    .qty-controls {
        display: flex;
        justify-content: center;
        align-items: center;
        gap: 12px;
        position: relative;
        z-index: 1;
    }
    .qty-controls button {
        background: linear-gradient(135deg, #ff6600, #ff0000);
        color: white;
        border: none;
        padding: 8px 12px;
        border-radius: 50%;
        cursor: pointer;
        font-size: 1rem;
        transition: all 0.3s;
        box-shadow: 0 0 12px rgba(255, 100, 80, 0.6),
                    0 0 18px rgba(255, 0, 0, 0.6);
    }
    .qty-controls button:hover {
        background: linear-gradient(135deg, #ff0000, #ff6600);
        transform: scale(1.2);
        box-shadow: 0 0 18px rgba(255,50,50,0.9),
                    0 0 25px rgba(255,140,0,0.9);
    }
    .qty-count {
        font-size: 1.1rem;
        font-weight: bold;
        color: #fff;
        min-width: 24px;
        text-align: center;
        padding: 4px 10px;
        background: rgba(255,255,255,0.1);
        border-radius: 12px;
        box-shadow: 0 0 10px rgba(0,255,255,0.5);
    }
    </style>
</head>
<body>

<div class="menu-container">
<% 
    if (menuList != null) {
        for (menu m : menuList) {
            int qtyInCart = 0;
            if (cart != null) {
                for (cartItems ci : cart) {
                    if (ci.getMenuID() == m.getMenuID()) {
                        qtyInCart = ci.getQuantity();
                        break;
                    }
                }
            }
%>
    <div class="menu-card">
        <div class="menu-image">
            <img src="<%= m.getImagePath() %>" alt="<%= m.getItemName() %>">
        </div>
        <h3><%= m.getItemName() %></h3>
        <p class="desc"><%= m.getDescription() %></p>
        <p class="price">₹<%= m.getPrice() %></p>

        <% if (qtyInCart == 0) { %>
            <!-- Show Add button if not in cart -->
            <form action="cart" method="post">
                <input type="hidden" name="menuId" value="<%= m.getMenuID() %>">
                <input type="hidden" name="itemName" value="<%= m.getItemName() %>">
                <input type="hidden" name="price" value="<%= m.getPrice() %>">
                <input type="hidden" name="quantity" value="1">
                <input type="hidden" name="restaurantId" value="<%= restaurantId %>">

                <button type="submit" name="action" value="add" class="add-btn">Add ➕</button>
            </form>
        <% } else { %>
            <!-- Show - qty + controls if in cart -->
            <div class="qty-controls">
                <form action="cart" method="post" style="display:inline;">
                    <input type="hidden" name="menuId" value="<%= m.getMenuID() %>">
                    <input type="hidden" name="itemName" value="<%= m.getItemName() %>">
                    <input type="hidden" name="price" value="<%= m.getPrice() %>">
                    <input type="hidden" name="quantity" value="1">
                    <input type="hidden" name="restaurantId" value="<%= restaurantId %>">
                    <button type="submit" name="action" value="decrease">➖</button>
                </form>
                <span class="qty-count"><%= qtyInCart %></span>
                <form action="cart" method="post" style="display:inline;">
                    <input type="hidden" name="menuId" value="<%= m.getMenuID() %>">
                    <input type="hidden" name="itemName" value="<%= m.getItemName() %>">
                    <input type="hidden" name="price" value="<%= m.getPrice() %>">
                    <input type="hidden" name="quantity" value="1">
                    <input type="hidden" name="restaurantId" value="<%= restaurantId %>">
                    <button type="submit" name="action" value="add">➕</button>
                </form>
            </div>
        <% } %>
    </div>
<% 
        }
    }
%>
</div>

</body>
</html>
