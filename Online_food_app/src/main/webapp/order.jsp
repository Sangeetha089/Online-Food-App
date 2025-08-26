<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>
<%
    response.setHeader("Cache-Control","no-cache,no-store,must-revalidate");
    response.setHeader("Pragma","no-cache");
    response.setDateHeader("Expires", 0);

    List<Map<String, Object>> orders = (List<Map<String, Object>>) request.getAttribute("orders");
    int orderCount = (orders != null) ? orders.size() : 0;
    String allParam = request.getParameter("all");
%>
<!DOCTYPE html>
<html>
<head>
    <title><%= "true".equals(allParam) ? "All Orders" : "My Orders" %> (<%= orderCount %>) | FoodDelivery</title>
    <style>
        @import url('https://fonts.googleapis.com/css2?family=Poppins:wght@400;700&display=swap');

        body {
            background-color: #0d0d0d;
            color: #eee;
            font-family: 'Poppins', sans-serif;
            margin: 0;
            padding: 30px 20px;
        }

        h1 {
            font-weight: 700;
            font-size: 2.8rem;
            text-align: center;
            margin-bottom: 40px;
            color: #00d4ff;
            text-shadow:
                0 0 10px #00d4ff,
                0 0 20px #ff00ff;
            letter-spacing: 1.2px;
        }

        nav {
            text-align: center;
            margin-bottom: 30px;
        }

        nav a {
            color: #00d4ff;
            text-decoration: none;
            margin: 0 15px;
            font-weight: 600;
            font-size: 1.1rem;
            transition: color 0.3s ease;
        }

        nav a:hover {
            color: #ff00ff;
        }

        .order-container {
            max-width: 1000px;
            margin: 0 auto;
        }

        .order-box {
            background: rgba(20, 20, 20, 0.9);
            padding: 25px 30px;
            margin-bottom: 25px;
            border-radius: 16px;
            box-shadow: 0 6px 20px rgba(0, 0, 0, 0.7), 0 0 15px rgba(255, 255, 255, 0.05);
            transition: transform 0.3s ease, box-shadow 0.3s ease;
        }

        .order-box:hover {
            transform: translateY(-6px);
            box-shadow: 0 0 25px #00d4ff, 0 0 30px #ff00ff;
        }

        .order-box b {
            color: #ffcc00;
            text-shadow: 0 0 10px #ffcc00;
        }

        .order-items {
            margin-top: 12px;
            padding-left: 18px;
            color: #ccc;
            font-size: 1.1rem;
            list-style-type: disc;
        }

        .order-items li {
            margin-bottom: 6px;
        }

        @media (max-width: 600px) {
            body {
                padding: 20px 10px;
            }
            h1 {
                font-size: 2.2rem;
            }
            .order-box {
                padding: 18px 20px;
            }
        }
    </style>
</head>
<body>

<h1>
    <%
        if ("true".equals(allParam)) {
            out.print("All Orders (" + orderCount + ")");
        } else {
            out.print("My Orders (" + orderCount + ")");
        }
    %>
</h1>

<nav>
    <a href="ViewResturant">Home</a> |
    <a href="order?action=list&ts=<%= System.currentTimeMillis() %>">My Orders</a> |
    <a href="order?action=list&all=true&ts=<%= System.currentTimeMillis() %>">All Orders</a>
</nav>

<div class="order-container">
<%
    if (orders == null || orders.isEmpty()) {
%>
    <p style="text-align:center;">No orders yet.</p>
<%
    } else {
        for (Map<String, Object> o : orders) {
%>
        <div class="order-box">
            <b>Order ID:</b> <%= o.get("id") %><br/>
            <b>User:</b> <%= o.get("user") %><br/>
            <b>Status:</b> <%= o.get("status") %><br/>
            <b>Date:</b> <%= o.get("date") %><br/>
            <b>Total:</b> ₹<%= o.get("total") %><br/>
            <b>Items:</b>
            <ul class="order-items">
                <%
                    List<?> items = (List<?>) o.get("items");
                    if (items != null) {
                        for (Object itemObj : items) {
                            if (itemObj instanceof com.tap.model.cartItems) {
                                com.tap.model.cartItems it = (com.tap.model.cartItems) itemObj;
                %>
                                <li><%= it.getItemName() %> x <%= it.getQuantity() %> = ₹<%= it.getPrice() * it.getQuantity() %></li>
                <%
                            }
                        }
                    }
                %>
            </ul>
        </div>
<%
        }
    }
%>

</div>

</body>
</html>
