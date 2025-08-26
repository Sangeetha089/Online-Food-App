<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    // ✅ Check login and order session attributes
    String user = (String) session.getAttribute("username");
    Integer orderId = (Integer) session.getAttribute("lastOrderId");

    if (user == null || orderId == null) {
        // 🚨 Not logged in or no recent order → redirect to login page
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <title>Order Confirmation | FoodDelivery</title>
    <style>
        @import url('https://fonts.googleapis.com/css2?family=Poppins:wght@400;700;900&display=swap');

        body {
            background-color: #0d0d0d;
            color: #eee;
            font-family: 'Poppins', sans-serif;
            margin: 0;
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 20px;
        }

        .confirm-box {
            background: rgba(20, 20, 20, 0.9);
            padding: 40px 50px;
            border-radius: 24px;
            box-shadow: 0 8px 28px rgba(0, 212, 255, 0.7), 0 0 36px rgba(255, 0, 255, 0.6);
            backdrop-filter: blur(18px);
            max-width: 420px;
            text-align: center;
            animation: fadeIn 1s ease forwards;
        }

        @keyframes fadeIn {
            from {
                opacity: 0;
                transform: translateY(25px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        h2 {
            color: #00d4ff;
            font-size: 3rem;
            font-weight: 900;
            margin-bottom: 25px;
            letter-spacing: 1.5px;
            text-shadow: 0 0 18px #00d4ff, 0 0 28px #ff00ff;
            user-select: none;
        }

        p {
            font-size: 1.25rem;
            margin-bottom: 30px;
            word-wrap: break-word;
        }

        .btn {
        display: inline-block;
            width: 100%;
            background: linear-gradient(135deg, #00d4ff, #ff00ff, #ffcc00);
            color: #111;
            padding: 14px 12px;
            border: none;
            border-radius: 30px;
            font-size: 1.6rem;
            text-decoration: none;
            font-weight: 900;
            user-select: none;
            cursor: pointer;
            transition: transform 0.2s ease, box-shadow 0.2s ease;
            letter-spacing: 1.5px;
        
            
        }

        .btn:hover {
        transform: scale(1.02);
        box-shadow: 0 0 35px rgba(0,255,255,1), 0 0 35px rgba(255,0,255,1);    
        }
    </style>
</head>
<body>
    <div class="confirm-box">
        <h2>Thank you, <%= user %>! 🎉</h2>
        <p>Your order <b>#<%= orderId %></b> has been confirmed and will be delivered soon.</p>
        <a href="ViewResturant" class="btn">More Restaurants</a>
    </div>
</body>
</html>
