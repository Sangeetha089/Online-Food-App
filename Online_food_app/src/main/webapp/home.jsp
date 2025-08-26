<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.tap.model.Restaurant" %>
<%
    List<Restaurant> list = (List<Restaurant>) request.getAttribute("allRestaurant");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Food Delivery - Home</title>
    <style>
        @import url('https://fonts.googleapis.com/css2?family=Poppins:wght@400;700&display=swap');

        body {
            font-family: 'Poppins', sans-serif;
            background-color: #0d0d0d;
            color: #eee;
            margin: 0;
            padding: 0;
        }

        header {
            background: rgba(20, 20, 20, 0.95);
            backdrop-filter: blur(10px);
            padding: 20px 40px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            box-shadow: 0 3px 14px rgba(0,0,0,0.8);
            position: sticky;
            top: 0;
            z-index: 100;
        }

        header .logo {
            font-size: 2.2rem;
            font-weight: 900;
            color: #00d4ff;
            text-shadow: 0 0 16px #00d4ff, 0 0 24px #ff00ff;
            text-decoration: none;
            letter-spacing: 1.1px;
            transition: transform 0.3s ease;
        }

        header .logo:hover { transform: scale(1.1); }

        header nav a {
            color: #eee;
            text-decoration: none;
            font-weight: 700;
            margin-left: 25px;
            font-size: 1.1rem;
            transition: color 0.3s ease;
        }

        header nav a:hover { color: #ff00ff; }

        .container {
            max-width: 1200px;
            margin: 30px auto;
            padding: 0 20px;
        }

        h1 {
            text-align: center;
            font-size: 3.2rem;
            font-weight: 900;
            text-transform: uppercase;
            margin-bottom: 40px;
            color: #00d4ff;
            text-shadow: 0 0 16px #00d4ff, 0 0 24px #ff00ff;
            letter-spacing: 2px;
        }

        .restaurant-wrapper {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
            gap: 32px;
        }

        .restaurant-card {
            background: repeating-linear-gradient(45deg, rgba(255,255,255,0.05) 0, rgba(255,255,255,0.05) 2px, transparent 2px, transparent 4px);
            backdrop-filter: blur(12px);
            border-radius: 18px;
            box-shadow: 0 8px 24px rgba(0,0,0,0.75), 0 0 15px rgba(255,255,255,0.07);
            color: #eee;
            text-decoration: none;
            overflow: hidden;
            display: flex;
            flex-direction: column;
            transition: transform 0.4s ease, box-shadow 0.4s ease;
        }

        .restaurant-card:hover {
            transform: translateY(-12px) scale(1.05);
            box-shadow: 0 0 30px #ff0, 0 0 45px #f0f;
        }

        .image-container img {
            width: 100%;
            height: 190px;
            object-fit: cover;
            transition: transform 0.45s ease;
        }

        .restaurant-card:hover .image-container img { transform: scale(1.1); filter: brightness(1.05); }

        .restaurant-details {
            padding: 22px 28px;
            flex-grow: 1;
            display: flex;
            flex-direction: column;
            justify-content: space-between;
        }

        .restaurant-details h3 {
            font-size: 1.5rem;
            font-weight: 900;
            margin-bottom: 10px;
            color: #fff;
            text-shadow: 0 0 12px #ff00ff, 0 0 20px #00d4ff;
        }

        .cuisines { font-size: 1rem; color: #ccc; font-style: italic; margin-bottom: 18px; }

        .info-row { display: flex; justify-content: space-between; align-items: center; }
        .info-row span {
            background: linear-gradient(135deg, #ff9966, #ff5e62);
            border-radius: 20px;
            padding: 7px 15px;
            font-size: 0.9rem;
            font-weight: 700;
            color: #fff;
            box-shadow: 0 0 14px rgba(255,120,120,0.7);
        }

        .rating-badge {
            display: flex;
            align-items: center;
            gap: 6px;
            font-weight: 800;
            color: #00fbd4;
            font-size: 1rem;
            text-shadow: 0 0 14px #00fbd4, 0 0 24px #00fbd4;
            transition: transform 0.3s ease;
        }

        .restaurant-card:hover .rating-badge { transform: scale(1.15); }
        .rating-badge img { width: 20px; height: 20px; }

        p.no-restaurants {
            text-align: center;
            margin-top: 80px;
            font-size: 1.4rem;
            font-weight: 700;
            color: #00d4ff;
            text-shadow: 0 0 15px #00d4ff, 0 0 25px #ff00ff;
        }

        @media (max-width: 600px) { .restaurant-wrapper { grid-template-columns: 1fr; } }
    </style>
</head>
<body>
<header>
    <a href="home.jsp" class="logo">FoodDelivery</a>
    <nav>
        <a href="login.jsp">Login</a>
        <a href="signup.jsp">Sign Up</a>
    </nav>
</header>

<div class="container">
    <h1>Top Restaurants</h1>
    
    <% if (list != null && !list.isEmpty()) {
        for (Restaurant r : list) { %>
        <a href="ViewMenu?restaurantId=<%= r.getRestaurantID() %>" class="restaurant-card">
            <div class="image-container">
                <img src="<%= r.getImagePath() %>" alt="<%= r.getName() %>">
            </div>
            <div class="restaurant-details">
                <h3><%= r.getName() %></h3>
                <p class="cuisines"><%= r.getCusineType() %></p>
                <div class="info-row">
                    <span>⏱ <%= r.getEta() %></span>
                    <div class="rating-badge">
                        <%= r.getRating() %>
                        <img alt="Rating star" src="https://img.icons8.com/fluency/48/star.png">
                    </div>
                </div>
            </div>
        </a>
    <% } } else { %>
        <p class="no-restaurants">No Restaurants Available..!!</p>
    <% } %>
</div>

</body>
</html>
