<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.tap.model.cartItems" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Your Cart | FoodDelivery</title>
<style>
/* Dark theme base */
body {
    background-color: #0d0d0d;
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    color: #f5f5f5;
    margin: 0;
    padding: 0;
}

/* Container */
.cart-container {
    max-width: 1200px;
    margin: 30px auto;
    padding: 20px;
    background: 
            repeating-linear-gradient(
                45deg,
                rgba(255,255,255,0.05) 0,
                rgba(255,255,255,0.05) 2px,
                transparent 2px,
                transparent 4px
            ); 
    backdrop-filter: blur(10px);
    border-radius: 16px;    
    box-shadow: 0 6px 20px rgba(0,0,0,0.7), 0 0 15px rgba(255,255,255,0.05);
    font-weight: 500;
}

/* Heading */
h2 {
    text-align: center;
    font-size: 3rem;
    font-weight: 900;
    color: #fff;
    margin-bottom: 35px;
    text-transform: uppercase;
    font-family: 'Segoe UI Black', Tahoma, Geneva, Verdana, sans-serif;
    text-shadow: 0 0 14px rgba(0,212,255,0.7),
                 0 0 22px rgba(255,0,255,0.6);
}

/* Cart Item */
.cart-item {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 20px 0;
    border-bottom: 1px solid rgba(255,255,255,0.15);
    font-size: 1.6rem;
    font-weight: 600;
}

.qty-control {
    display: flex;
    align-items: center;
    gap: 12px;
}

/* Buttons */
.qty-btn {
    background: linear-gradient(135deg, #ff6f61, #ff00ff);
    color: #fff;
    border: none;
    padding: 8px 16px;
    border-radius: 20px;
    cursor: pointer;
    font-weight: 700;
    box-shadow: 0 0 12px rgba(255,80,180,0.7), 0 0 18px rgba(255,0,255,0.6);
    transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.qty-btn:hover {
    transform: scale(1.1);
    box-shadow: 0 0 24px rgba(255,20,147,0.9), 0 0 30px rgba(255,0,255,0.8);
}

/* Quantity number */
.qty-control span {
    font-size: 1.2rem;
    font-weight: 700;
    color: #00d4ff;
    text-shadow: 0 0 10px rgba(0,212,255,0.8);
}

/* Total Amount */
.total {
    text-align: right;
    font-size: 2rem;
    font-weight: 900;
    margin-top: 30px;
    color: #00d4ff;
    text-shadow: 0 0 14px rgba(0,212,255,0.7), 0 0 22px rgba(255,0,255,0.6);
}

/* Checkout Button */
.checkout-btn {
            display: block;
            margin: 40px auto 0;
            padding: 14px 28px;
            width: 380px;
            background: linear-gradient(135deg, #00d4ff, #ff00ff, #ffcc00);
            color: #111;
            text-align: center;
            font-weight: 900;
            border: none;
            border-radius: 30px;
            font-size: 1.5rem;           
            cursor: pointer;
            transition: transform 0.2s ease, box-shadow 0.2s ease;
            letter-spacing: 1.5px;

}

.checkout-btn:hover {
    transform: scale(1.05);
    box-shadow: 0 0 35px rgba(0,255,255,1), 0 0 40px rgba(255,0,255,1);
}
</style>
</head>
<body>

<h2>Your Cart</h2>

<div class="cart-container">
<%
    List<cartItems> cart = (List<cartItems>) session.getAttribute("cart");
    double total = 0;
    Integer restaurantId = (Integer) session.getAttribute("restaurantId");
    if (restaurantId == null) {
        restaurantId = -1;
    }

    if (cart != null && !cart.isEmpty()) {
        for (cartItems item : cart) {
            total += item.getPrice() * item.getQuantity();
        }
        // Update session attributes
        session.setAttribute("cart", cart);
        session.setAttribute("totalAmount", total);
        session.setAttribute("restaurantId", restaurantId);
%>

    <% for (cartItems item : cart) { %>
        <div class="cart-item">
            <div>
                <strong><%= item.getItemName() %></strong><br>
                ₹<%= item.getPrice() %>
            </div>
            <div class="qty-control">
                <!-- Decrease button -->
                <form action="cart" method="post" style="display:inline;">
                    <input type="hidden" name="menuId" value="<%= item.getMenuID() %>">
                    <input type="hidden" name="itemName" value="<%= item.getItemName() %>">
                    <input type="hidden" name="price" value="<%= item.getPrice() %>">
                    <input type="hidden" name="quantity" value="1">
                    <input type="hidden" name="restaurantId" value="<%= restaurantId %>">
                    <button type="submit" name="action" value="decrease" class="qty-btn">-</button>
                </form>

                <span><%= item.getQuantity() %></span>

                <!-- Increase button -->
                <form action="cart" method="post" style="display:inline;">
                    <input type="hidden" name="menuId" value="<%= item.getMenuID() %>">
                    <input type="hidden" name="itemName" value="<%= item.getItemName() %>">
                    <input type="hidden" name="price" value="<%= item.getPrice() %>">
                    <input type="hidden" name="quantity" value="1">
                    <input type="hidden" name="restaurantId" value="<%= restaurantId %>">
                    <button type="submit" name="action" value="add" class="qty-btn">+</button>
                </form>
            </div>
        </div>
    <% } %>

    <div class="total">Total: ₹<%= total %></div>

    <form action="checkout.jsp" method="get">
        <input type="hidden" name="totalAmount" value="<%= total %>">
        <input type="hidden" name="restaurantId" value="<%= restaurantId %>">
        <button type="submit" class="checkout-btn">Proceed to Checkout</button>
    </form>

<%
    } else {
%>
    <p style="text-align:center; color:#888;">Your cart is empty.</p>
<%
    }
%>
</div>

</body>
</html>
