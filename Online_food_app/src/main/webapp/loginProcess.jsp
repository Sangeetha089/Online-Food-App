<%@ page import="java.sql.*" %>
<%
    String username = request.getParameter("username");
    String password = request.getParameter("password");
    String redirect = request.getParameter("redirect");
    boolean valid = false;

    // Add a short delay to show loading animation (optional)
    try { Thread.sleep(1000); } catch(Exception e) {}

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/food_app","root","Sangee@89");
        PreparedStatement ps = con.prepareStatement("SELECT * FROM user WHERE username=? AND password=?");
        ps.setString(1, username);
        ps.setString(2, password);
        ResultSet rs = ps.executeQuery();
        if(rs.next()) valid = true;
        con.close();
    } catch(Exception e) { out.print(e); }

    if(valid) {
        session.setAttribute("user", username);
        if(redirect != null && !redirect.isEmpty()) {
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login Successful</title>
    <style>
        @import url('https://fonts.googleapis.com/css2?family=Poppins:wght@400;700;900&display=swap');

        body {
            font-family: 'Poppins', sans-serif;
            background: #0d0d0d;
            color: #eee;
            margin: 0;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }
        .message-box {
            text-align: center;
            background: rgba(20,20,20,0.85);
            padding: 40px 60px;
            border-radius: 20px;
            box-shadow: 0 6px 28px rgba(0,212,255,0.7), 0 0 36px rgba(255,0,255,0.6);
            backdrop-filter: blur(15px);
            animation: fadeIn 0.8s ease-in-out forwards;
        }
        .message-box h2 {
            color: #00ffcc;
            margin-bottom: 15px;
            font-size: 3rem;
            font-weight: 900;
            text-shadow: 0 0 16px #00ffcc, 0 0 28px #ff00ff;
            user-select: none;
        }
        .message-box p {
            font-size: 1.2rem;
            user-select: none;
        }
        .loader {
            border: 6px solid rgba(255,255,255,0.15);
            border-top: 6px solid #00ffcc;
            border-radius: 50%;
            width: 50px;
            height: 50px;
            margin: 30px auto 0;
            animation: spin 1.2s linear infinite;
        }
        @keyframes spin {
            0% { transform: rotate(0deg); }
            100% { transform: rotate(360deg); }
        }
        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(30px); }
            to { opacity: 1; transform: translateY(0); }
        }
    </style>
    <meta http-equiv="refresh" content="1;URL=<%=redirect%>">
</head>
<body>
    <div class="message-box">
        <h2>Login Successful!</h2>
        <p>Redirecting to your page...</p>
        <div class="loader"></div>
    </div>
</body>
</html>
<%
        } else {
            response.sendRedirect("home.jsp");
        }
    } else {
        response.sendRedirect("login.jsp?error=1&redirect="+(redirect!=null?redirect:""));
    }
%>
