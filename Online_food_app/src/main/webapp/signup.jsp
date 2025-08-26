<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <title>Sign Up | FoodDelivery</title>
    <style>
        @import url('https://fonts.googleapis.com/css2?family=Poppins:wght@400;700;900&display=swap');

        body {
            background-color: #0d0d0d;
            color: #eee;
            font-family: 'Poppins', sans-serif;
            margin: 0;
            padding: 0;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .signup-container {
            background: 
            repeating-linear-gradient(
                45deg,
                rgba(255,255,255,0.05) 0,
                rgba(255,255,255,0.05) 2px,
                transparent 2px,
                transparent 4px
            );
            padding: 40px 45px;
            border-radius: 24px;
            width: 390px;
            box-shadow: 0 8px 26px rgba(0, 212, 255, 0.6), 0 0 38px rgba(255, 0, 255, 0.5);
            backdrop-filter: blur(16px);
            animation: fadeIn 1s ease forwards;
            text-align: center;
            user-select: none;
        }

        @keyframes fadeIn {
            from {opacity: 0; transform: translateY(20px);}
            to {opacity: 1; transform: translateY(0);}
        }

        h2 {
            font-weight: 900;
            color: #00d4ff;
            margin-bottom: 35px;
            font-size: 3rem;
            text-shadow: 0 0 18px #00d4ff, 0 0 28px #ff00ff;
            letter-spacing: 1.5px;
        }

        form {
            display: flex;
            flex-direction: column;
            gap: 18px;
        }

        label {
            color: #ccc;
            font-weight: 700;
            font-size: 1.1rem;
            text-align: left;
            display: block;
            margin-bottom: 6px;
        }

        input[type="text"], input[type="email"], input[type="password"], select {
            padding: 14px 20px;
            border-radius: 16px;
            border: none;
            background: rgba(255,255,255,0.07);
            color: #eee;
            font-size: 1.1rem;
            box-shadow:
                inset 0 0 14px rgba(255,255,255,0.14),
                inset 0 0 25px rgba(255,255,255,0.09);
            transition: background-color 0.3s ease, box-shadow 0.3s ease;
            width: 100%;
        }

        input::placeholder {
            color: #999;
            font-weight: 500;
        }

        input:focus, select:focus {
            background: rgba(0, 212, 255, 0.18);
            outline: none;
            box-shadow: 0 0 28px #00fff7, inset 0 0 32px rgba(0,255,255,0.3);
            color: white;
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
            transform: scale(1.05);
            box-shadow: 0 0 52px #00ffff, 0 0 62px #ff00ff;
            color: #000;
        }

        .message {
            margin-top: 20px;
            font-size: 1.1rem;
        }

        .error {
            color: #ff5555;
            font-weight: 700;
        }

        .success {
            color: #55ffaa;
            font-weight: 700;
        }
    </style>
</head>
<body>
    <div class="signup-container">
        <h2>🍔 Create Your Account</h2>
        <form action="signup" method="post" autocomplete="off">
            <label for="username">Username</label>
            <input type="text" id="username" name="username" placeholder="Enter username" required>

            <label for="email">Email</label>
            <input type="email" id="email" name="email" placeholder="Enter email" required>

            <label for="password">Password</label>
            <input type="password" id="password" name="password" placeholder="Enter password" required>

            <label for="address">Address</label>
            <input type="text" id="address" name="address" placeholder="Enter address" required>

            <label for="phone">Phone Number</label>
            <input type="text" id="phone" name="phone" placeholder="10-digit phone number" required>

            <label for="role">Role</label>
            <select id="role" name="role" required>
                <option value="customer" selected>Customer</option>
                <option value="restaurantAdmin">Restaurant Admin</option>
                <option value="deliveryAgent">Delivery Agent</option>
                <option value="superAdmin">Super Admin</option>
            </select>

            <button type="submit">Sign Up</button>
        </form>

        <% if(request.getAttribute("error") != null) { %>
            <p class="message error"><%= request.getAttribute("error") %></p>
        <% } %>

        <% if(request.getAttribute("success") != null) { %>
            <p class="message success"><%= request.getAttribute("success") %></p>
        <% } %>
    </div>
</body>
</html>
