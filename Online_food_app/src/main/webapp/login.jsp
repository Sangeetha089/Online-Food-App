<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String redirect = request.getParameter("redirect");
    if(redirect == null) redirect = "home.jsp";
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>Login | FoodDelivery</title>
    <style>
        @import url('https://fonts.googleapis.com/css2?family=Poppins:wght@400;700;900&display=swap');

        body {
            background: #0d0d0d;
            font-family: 'Poppins', sans-serif;
            color: #eee;
            margin: 0;
            padding: 0;
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .login-container {
            background: 
            repeating-linear-gradient(
                45deg,
                rgba(255,255,255,0.05) 0,
                rgba(255,255,255,0.05) 2px,
                transparent 2px,
                transparent 4px
            );
            padding: 40px 45px;
            border-radius: 20px;
            width: 350px;
            box-shadow: 0 6px 24px rgba(0, 212, 255, 0.5), 0 0 28px rgba(255, 0, 255, 0.4);
            backdrop-filter: blur(15px);
            animation: fadeIn 1s ease forwards;
            text-align: center;
        }

        @keyframes fadeIn {
            from {opacity: 0; transform: translateY(20px);}
            to {opacity: 1; transform: translateY(0);}
        }

        h2 {
            font-weight: 900;
            font-size: 3rem;
            margin-bottom: 30px;
            color: #00d4ff;
            text-shadow: 0 0 16px #00d4ff, 0 0 24px #ff00ff;
            user-select: none;
            letter-spacing: 1.4px;
        }

        form {
            display: flex;
            flex-direction: column;
        }

        input[type="text"], input[type="password"] {
            padding: 14px 18px;
            margin-bottom: 25px;
            border-radius: 12px;
            border: none;
            background: rgba(255,255,255,0.05);
            color: #ccc;
            font-size: 1.1rem;
            box-shadow:
                inset 0 0 12px rgba(255,255,255,0.12),
                inset 0 0 20px rgba(255,255,255,0.08);
            transition: background-color 0.3s ease, box-shadow 0.3s ease;
        }

        input[type="text"]::placeholder,
        input[type="password"]::placeholder {
            color: #888;
            font-weight: 500;
        }

        input[type="text"]:focus, input[type="password"]:focus {
            outline: none;
            background: rgba(0, 212, 255, 0.15);
            color: #fff;
            box-shadow: 0 0 18px #00fff7, inset 0 0 25px rgba(0, 255, 255, 0.3);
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
        box-shadow: 0 0 35px rgba(0,255,255,1), 0 0 35px rgba(255,0,255,1);    
        }

        .signup-link {
            margin-top: 20px;
            font-size: 1.1rem;
            color: #aaa;
            user-select: none;
        }

        .signup-link a {
            color: #00d4ff;
            text-decoration: none;
            transition: color 0.3s ease;
        }

        .signup-link a:hover {
            color: #ff00ff;
        }

        .error {
            color: #ff5555;
            margin-top: 12px;
            font-size: 1rem;
            font-weight: 700;
            user-select: none;
        }
    </style>
</head>
<body>
    <div class="login-container">
        <h2>Login</h2>

        <form action="${pageContext.request.contextPath}/login" method="post" autocomplete="off">
            <input type="text" name="username" required placeholder="Username" autofocus>
            <input type="password" name="password" required placeholder="Password">
            <input type="hidden" name="redirect" value="<%=redirect%>">

            <button type="submit">Login</button>
        </form>

        <p class="signup-link">Don't have an account? <a href="signup.jsp">Sign Up</a></p>

        <% if(request.getAttribute("error") != null) { %>
            <p class="error"><%= request.getAttribute("error") %></p>
        <% } %>
    </div>
</body>
</html>
