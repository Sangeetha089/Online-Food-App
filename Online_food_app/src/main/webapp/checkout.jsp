<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    Double totalAmount = (Double) session.getAttribute("totalAmount");
    Integer restaurantId = (Integer) session.getAttribute("restaurantId");
    if (totalAmount == null) totalAmount = 0.0;
    if (restaurantId == null) restaurantId = 0;
%>
<!DOCTYPE html>
<html>
<head>
    <title>Checkout | FoodDelivery</title>
    <style>
        @import url('https://fonts.googleapis.com/css2?family=Poppins:wght@400;700;900&display=swap');

        body {
            background-color: #0d0d0d;
            color: #eee;
            font-family: 'Poppins', sans-serif;
            margin: 0;
            padding: 0;
        }

        .checkout-container {
            max-width: 480px;
            margin: 60px auto;
             background: 
            repeating-linear-gradient(
                45deg,
                rgba(255,255,255,0.08) 0,
                rgba(255,255,255,0.08) 2px,
                transparent 2px,
                transparent 4px
            );
            
            padding: 30px 35px;
            border-radius: 18px;
            box-shadow: 0 6px 20px rgba(0,0,0,0.85), 0 0 35px rgba(255, 255, 255, 0.04);
            backdrop-filter: blur(12px);
        }

        h2 {
            text-align: center;
            font-weight: 900;
            font-size: 3.2rem;
            margin-bottom: 30px;
            color: #00d4ff;
            text-shadow: 0 0 16px #00d4ff, 0 0 24px #ff00ff;
            letter-spacing: 1.2px;
        }

        label {
            display: block;
            margin-bottom: 10px;
            font-weight: 700;
            font-size: 1.1rem;
            color: #ccc;
            text-shadow: 0 0 8px rgba(255, 255, 255, 0.1);
        }

        input[type="text"], select {
            width: 100%;
            padding: 14px 18px;
            margin-bottom: 26px;
            border-radius: 12px;
            border: none;
            background: rgba(255,255,255,0.05);
            color: #eee;
            font-size: 1.1rem;
            box-shadow: inset 0 0 12px rgba(255,255,255,0.1);
            transition: background-color 0.3s ease;
        }

        input[type="text"]:focus, select:focus {
            background: rgba(0,212,255,0.15);
            outline: none;
            box-shadow: 0 0 20px #00d4ff;
            color: white;
        }

        p {
            font-size: 1.2rem;
            margin-bottom: 20px;
            color: #ececec;
            text-align: center;
            letter-spacing: 0.02em;
        }

        button {
            width: 100%;
            background: linear-gradient(135deg, #00d4ff, #ff00ff, #ffcc00);
            color: #111;
            padding: 10px;
            border: none;
            border-radius: 30px;
            font-size: 1.6rem;
            font-weight: 900;
            cursor: pointer;
            transition: transform 0.2s ease, box-shadow 0.2s ease;
            letter-spacing: 1.5px;
        }

        button:hover {
        transform: scale(1.02);
        box-shadow: 0 0 35px rgba(0,255,255,1), 0 0 10px rgba(255,0,255,1);
          }
    </style>
</head>
<body>

<div class="checkout-container">
    <h2>🛒 Checkout</h2>

    <p><strong>Restaurant ID:</strong> <%= restaurantId %></p>
    <p><strong>Total Amount:</strong> ₹<%= totalAmount %></p>

    <form action="placeOrder" method="post">
        <input type="hidden" name="restaurantId" value="<%= restaurantId %>">
        <input type="hidden" name="totalAmount" value="<%= totalAmount %>">

        <label for="address">Delivery Address:</label>
        <input type="text" id="address" name="address" required placeholder="Enter your delivery address">

        <label for="paymentMethod">Payment Method:</label>
        <select id="paymentMethod" name="paymentMethod" required>
            <option value="">Select Payment Method</option>
            <option value="COD">Cash on Delivery</option>
            <option value="CARD">Credit/Debit Card</option>
            <option value="UPI">UPI</option>
        </select>

        <button type="submit">✅ Place Order</button>
    </form>
</div>

</body>
</html>
