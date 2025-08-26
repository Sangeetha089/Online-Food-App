<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <title>Logged Out | FoodDelivery</title>
    <style>
        @import url('https://fonts.googleapis.com/css2?family=Poppins:wght@400;700;900&display=swap');

        body {
            font-family: 'Poppins', sans-serif;
            background-color: #0d0d0d;
            color: #eee;
            margin: 0;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }

        .logout-box {
            background: 
            repeating-linear-gradient(
                45deg,
                rgba(255,255,255,0.05) 0,
                rgba(255,255,255,0.05) 2px,
                transparent 2px,
                transparent 4px
            );
            padding: 50px 60px;
            border-radius: 24px;
            box-shadow: 0 6px 28px rgba(0,213,255,0.6), 0 0 38px rgba(255,0,255,0.6);
            backdrop-filter: blur(18px);
            max-width: 460px;
            width: 100%;
            text-align: center;
            animation: fadeIn 1s ease forwards;
            user-select: none;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(25px);}
            to { opacity: 1; transform: translateY(0);}
        }

        .emoji {
            font-size: 64px;
            margin-bottom: 25px;
            user-select: none;
        }

        h2 {
            color: #00d4ff;
            font-size: 2.8rem;
            font-weight: 900;
            margin-bottom: 20px;
            letter-spacing: 1.4px;
            text-shadow: 0 0 18px #00d4ff, 0 0 28px #ff00ff;
        }

        p {
            font-size: 1.3rem;
            margin-bottom: 35px;
            color: #ddd;
        }

        .btn {
            
            display: inline-block;
            width: 100%;
            background: linear-gradient(135deg, #00d4ff, #ff00ff, #ffcc00);
            color: #111;
            padding: 10px 5px;
            border: none;
            border-radius: 30px;
            font-size: 1.5rem;
            text-decoration: none;
            font-weight: 900;
            user-select: none;
            cursor: pointer;
            transition: transform 0.2s ease, box-shadow 0.2s ease;
        }

        .btn:hover {
           transform: scale(1.02);
        box-shadow: 0 0 35px rgba(0,255,255,1), 0 0 35px rgba(255,0,255,1);    
        
        }
    </style>
</head>
<body>
    <div class="logout-box">
        <div class="emoji">✅</div>
        <h2>You have been logged out</h2>
        <p>Thank you for using our Online Food App.</p>
        <a href="login.jsp" class="btn">🔑 Login Again</a><br><br>
        <a href="ViewResturant" class="btn">View Restaurants</a>
    </div>
</body>
</html>
