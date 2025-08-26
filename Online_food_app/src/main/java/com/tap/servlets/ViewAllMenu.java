package com.tap.servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.tap.devps.menudao_impl;
import com.tap.model.menu;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ViewMenu")
public class ViewAllMenu extends HttpServlet {
	@Override
	    protected void service(HttpServletRequest req,HttpServletResponse resp) 
	    		throws ServletException, IOException {
	   
		 String idParam = req.getParameter("restaurantId");
	        System.out.println("Restaurant ID received: " + idParam);

	        if (idParam != null && !idParam.trim().isEmpty()) {
	            try {
	                int restaurantId = Integer.parseInt(idParam);

	                menudao_impl menuDAO = new menudao_impl();
	                List<menu> menuList = menuDAO.getAllMenus(restaurantId); // ✅ Filtered list

	                if (menuList == null) {
	                    menuList = new ArrayList<>();
	                }

	                System.out.println("Menus found: " + menuList.size());

	                req.setAttribute("menu", menuList);
	                req.setAttribute("restaurantId", restaurantId);
	                req.getRequestDispatcher("/ViewMenu.jsp").forward(req, resp);

	            } catch (NumberFormatException e) {
	                resp.sendRedirect("ViewResturant");
	            }
	        } else {
	            resp.sendRedirect("ViewResturant");
	        }
	}
}


