package com.tap.servlets;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;

import com.tap.util.DBconnection;

@WebServlet("/signup")
public class signup extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Forward GET to signup.jsp
        RequestDispatcher rd = request.getRequestDispatcher("signup.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get parameters from form
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String address = request.getParameter("address");
        String phone = request.getParameter("phone");
        String role= request.getParameter("role");

        try (Connection con = DBconnection.getConnection()) {

            // Check if username or email already exists
            PreparedStatement check = con.prepareStatement(
                "SELECT * FROM user WHERE username = ? OR email = ?"
            );
            check.setString(1, username);
            check.setString(2, email);
            ResultSet rs = check.executeQuery();

            if(rs.next()) {
                request.setAttribute("error", "Username or Email already exists!");
                RequestDispatcher rd = request.getRequestDispatcher("signup.jsp");
                rd.forward(request, response);
                return;
            }

            // Insert new user with address and phoneNumber
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO user (username, email, password, address, phone, role) VALUES (?, ? ,?,?, ?, ?)"
            );
            ps.setString(1, username);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, address);
            ps.setString(5, phone);
            ps.setString(6, role);

            int i = ps.executeUpdate();
            if(i > 0) {
                request.setAttribute("success", "Account created successfully! Login now.");
                RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
                rd.forward(request, response);
            } else {
                request.setAttribute("error", "Sign up failed. Try again!");
                RequestDispatcher rd = request.getRequestDispatcher("signup.jsp");
                rd.forward(request, response);
            }

        } catch(Exception e) {
            e.printStackTrace();
            response.getWriter().println("❌ Sign Up error: " + e.getMessage());
        }
    }
}