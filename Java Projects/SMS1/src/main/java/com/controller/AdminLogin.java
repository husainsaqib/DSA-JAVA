package com.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.ResultSet;

import com.db.DatabaseConfig;

/**
 * Servlet implementation class AdminLogin
 */
@WebServlet("/AdminLogin")
public class AdminLogin extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try
		{
		   

			DatabaseConfig d= new DatabaseConfig();
		

		String user=request.getParameter("auser");
		String pass=request.getParameter("apass");

		
		ResultSet rs=d.checklogin(user, pass);
		if (rs != null && rs.next()) {

		    HttpSession s = request.getSession();

		    s.setAttribute("auser", rs.getString("aname"));

		    response.sendRedirect("admindashboard.jsp");

		} else {

		    response.sendRedirect("adminDAO.jsp");
		}
		}catch(Exception r) {
			  r.printStackTrace();
	            response.setContentType("text/html");
	            response.getWriter().println("Login Error: " + r.getMessage());
		}
	}

}
