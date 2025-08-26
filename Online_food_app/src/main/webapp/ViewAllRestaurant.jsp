<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.tap.model.Restaurant"%>
<%
    String username = (String) session.getAttribute("username");
    Integer cartCount = (Integer) session.getAttribute("cartCount");
    if (cartCount == null) {
        cartCount = 0;
    }
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Restaurants | Foodie Express</title>

<!-- Bootstrap Icons CSS -->
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css">

<style>
/* Reset */
* { margin: 0; padding: 0; box-sizing: border-box; }

/* ===== BODY BLACK THEME ===== */
body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background: #0d0d0d;
        color: #f5f5f5;
        margin: 0;
        padding: 0;
        min-height: 100vh;
        display: flex;
        flex-direction: column;
    }

/* ===== HEADER ===== */
header {
    background: rgba(20, 20, 20, 0.95);
    backdrop-filter: blur(10px);
    padding: 15px 40px;
    display: flex;
    justify-content: space-between;
    align-items: center;
    box-shadow: 0 3px 12px rgba(0,0,0,0.8);
    position: sticky;
    top: 0;
    z-index: 100;
}

/* ==== LOGO ==== */
header .logo {
    font-size: 2rem;
    font-weight: 900;
    letter-spacing: 1px;
    background: linear-gradient(90deg, #008080, #00CED1, #7FFF00);
   
     -webkit-background-clip: text;
    -webkit-text-fill-color: transparent;
    transition: transform 0.3s ease;
}
header .logo:hover {
    transform: scale(1.1);
}

/* NAV LINKS */
header nav { display: flex; gap: 20px; }
header nav a {
    text-decoration: none;
    font-weight: 600;
    padding: 8px 16px;
    border-radius: 20px;
    background: #1e1e1e;
    color: #eee;
    transition: all 0.3s;
    position: relative;
}
header nav a:hover {
    background: linear-gradient(135deg, #ff6f61, #ff00ff);
    color: #fff;
    box-shadow: 0 0 15px rgba(255,80,180,0.7),
                0 0 20px rgba(0,200,255,0.5);
}

/* USER INFO */
.user-info { display:flex; align-items:center; gap:12px; color: #ddd; font-weight: 600; }
.user-info span {
    font-size: 1rem;
    user-select: none;
}
.user-info i.bi-person {
    font-size: 35px;
    color: #888;
    border-radius: 50%;
    border: 2px solid #444;
    padding: 6px;
    box-shadow: 0 0 8px rgba(0,255,255,0.6),
                0 0 12px rgba(255,0,255,0.5);
    transition: transform 0.3s ease;
    cursor: default;
}
.user-info i.bi-person:hover {
    transform: scale(1.1);
}
.user-info a {
    color: #ff6699;
    font-weight: 700;
    text-decoration: none;
    padding: 6px 14px;
    border-radius: 12px;
    transition: background 0.3s, color 0.3s;
}
.user-info a:hover {
    background: #ff3399;
    color: white;
}

/* CART ICON */
.cart {
    font-size: 1.5rem;
    position: relative;
    color: #00d4ff;
    cursor: pointer;
    transition: color 0.3s ease, transform 0.3s ease;
}
.cart:hover {
    color: #ff6f61;
    transform: scale(1.2);
    text-shadow: 0 0 8px #ff6f61;
}
.cart span {
    position: absolute;
    top: -7px;
    right: -12px;
    background: #ff00aa;
    color: #fff;
    font-size: 0.75rem;
    font-weight: bold;
    padding: 4px 7px;
    border-radius: 50%;
    box-shadow: 0 0 10px rgba(255,0,200,0.8);
}

/* ===== PAGE CONTAINER ===== */
.page-container {
    max-width: 1200px;
    margin: 30px auto 60px;
    padding: 0 20px;
    flex-grow: 1;
}

/* ===== APP FEATURES SECTION ===== */
.app-features {
    display: flex;
    flex-wrap: wrap;
    justify-content: space-around;
    gap: 28px;
    margin-bottom: 50px;
}

.feature-card {
    flex: 1 1 260px;
    background:
        repeating-linear-gradient(
            45deg,
            rgba(255,255,255,0.05) 0,
            rgba(255,255,255,0.05) 2px,
            transparent 2px,
            transparent 4px
        );
    backdrop-filter: blur(14px);
    border-radius: 16px;
    padding: 25px 18px;
    box-shadow: 0 6px 20px rgba(0,0,0,0.7), 0 0 15px rgba(255,255,255,0.05);
    color: #fff;
    text-align: center;
    transition: transform 0.4s ease, box-shadow 0.4s ease;
    user-select: none;
}
.feature-card:hover {
    transform: translateY(-8px);
    box-shadow: 0 0 25px rgba(255, 20, 147, 0.7), 
                0 0 45px rgba(0,153,255,0.6);
}
.feature-card h3 {
    margin-bottom: 14px;
    font-weight: 700;
    color: #ff66cc;
    text-shadow: 0 0 12px #ff66cc, 0 0 22px #ff3399;
}
.feature-card p {
    color: #ccc;
    font-size: 1rem;
    line-height: 1.4;
}

/* ===== MAIN TITLE ===== */
h1 {
    text-align: center;
    font-size: 2.8rem;
    font-weight: 900;
    color: #fff;
    margin-bottom: 35px;
    text-transform: uppercase;
    text-shadow: 0 0 14px rgba(0,212,255,0.7),
                 0 0 22px rgba(255,0,255,0.6);
}

/* ===== RESTAURANTS GRID ===== */
.restaurant-wrapper {
    display: grid;
    gap: 28px;
    grid-template-columns: repeat(auto-fit, minmax(260px, 1fr));
}

/* ===== GLASSY HALF-WHITE CARDS ===== */
.restaurant-card {
    background: 
            repeating-linear-gradient(
                45deg,
                rgba(255,255,255,0.05) 0,
                rgba(255,255,255,0.05) 2px,
                transparent 2px,
                transparent 4px
            );
    backdrop-filter: blur(12px);
    border-radius: 16px;
    overflow: hidden;
    color: #fff;
    text-decoration: none;
    box-shadow: 0 6px 20px rgba(0,0,0,0.7), 0 0 15px rgba(255,255,255,0.05);
    transition: all 0.4s ease;
    position: relative;
}
.restaurant-card:hover {
    transform: translateY(-10px) scale(1.05);
    box-shadow: 0 0 25px rgba(255, 20, 147, 0.7), 
                0 0 50px rgba(0,153,255,0.6);
}

/* IMAGE */
.restaurant-card img {
    width: 100%;
    height: 180px;
    object-fit: cover;
    border-bottom: 1px solid rgba(255,255,255,0.15);
    transition: all 0.4s;
}
.restaurant-card:hover img {
    transform: scale(1.07);
    box-shadow: 0 0 15px rgba(255,255,255,0.4);
}

/* DETAILS */
.restaurant-details {
    padding: 15px;
    position: relative;
    z-index: 1;
}
.restaurant-details h3 {
    font-size: 1.3rem;
    font-weight: 600;
    margin-bottom: 6px;
    color: #fff;
    text-shadow: 0 0 6px rgba(255,0,255,0.4), 0 0 10px rgba(0,200,255,0.4);
}
.cuisines {
    font-size: 0.9rem;
    color: #ddd;
    margin-bottom: 12px;
    font-style: italic;
}
.info-row {
    display: flex;
    justify-content: space-between;
    align-items: center;
}

/* Rating + ETA */
.rating-badge {
    font-weight: bold;
    color: #00fbd4;
    display: flex;
    align-items: center;
    gap: 5px;
    text-shadow: 0 0 6px #00ffc3, 0 0 10px #00e5ff;
}
.rating-badge img {
    width: 16px;
    height: 16px;
}
.info-row span {
    background: linear-gradient(135deg, #ff9966,#ff5e62);
    border-radius: 18px;
    padding: 6px 12px;
    font-size: 0.85rem;
    font-weight: 600;
    color: #fff;
    box-shadow: 0 0 14px rgba(255,120,120,0.6);
}
</style>
</head>
<body>

<header>
    <a href="ViewResturant" class="logo">🍽Foodie Express.!!🚂💨</a>
    <nav>
        <% if (username != null) { %>
            <div class="user-info">
                <span>Hi, <%= username %></span>
                <i class="bi bi-person"></i>
                <a href="logout">Logout</a>
                <a href="order" class="cart">🛒
                    <% if (cartCount > 0) { %><span><%= cartCount %></span><% } %>
                </a>
            </div>
        <% } else { %>
            <a href="login.jsp">Login</a>
            <a href="signup.jsp">Sign Up</a>
        <% } %>
    </nav>
</header>

<div class="page-container">

    <!-- Positive Feature Points Section -->
    <section class="app-features">
        <div class="feature-card">
            <h3>Fast Delivery</h3>
            <p>Get your favorite meals delivered to your doorstep in record time.</p>
        </div>
        <div class="feature-card">
            <h3>Wide Restaurant Choices</h3>
            <p>Explore a broad variety of cuisines from local favorites to international brands.</p>
        </div>
        <div class="feature-card">
            <h3>Easy Ordering</h3>
            <p>Intuitive app interface lets you order your meals effortlessly.</p>
        </div>
        <div class="feature-card">
            <h3>Secure Payment</h3>
            <p>Multiple payment options with industry-standard security for a safe checkout.</p>
        </div>
        <div class="feature-card">
            <h3>Real-Time Tracking</h3>
            <p>Track your order live and stay updated until it arrives.</p>
        </div>
    </section>

    <h1>Discover Restaurants Near You</h1>
    <div class="restaurant-wrapper">
        <%
        List<Restaurant> list = (List<Restaurant>) request.getAttribute("allRestaurant");
        if(list != null && !list.isEmpty()){
            for(Restaurant r : list){
        %>
        <a href="ViewMenu?restaurantId=<%= r.getRestaurantID() %>" class="restaurant-card">
            <img src="<%= r.getImagePath() %>" alt="<%= r.getName() %>"/>
            <div class="restaurant-details">
                <h3><%= r.getName() %></h3>
                <p class="cuisines"><%= r.getCusineType() %></p>
                <div class="info-row">
                    <div class="rating-badge">
                        <%= r.getRating() %>
                        <img src="https://img.icons8.com/fluency/48/star.png" alt="star"/>
                    </div>
                    <span>⏱ <%= r.getEta() %></span>
                </div>
            </div>
        </a>
        <%  }  } else { %>
            <p style="text-align:center; color:#888;">No Restaurants Available..!!</p>
        <% } %>
    </div>
</div>

</body>
</html>
