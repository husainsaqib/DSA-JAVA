package com.controller;
import com.db.DatabaseConfig;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.ResultSet;



/**
 * Servlet implementation class StudentLogin
 */
@WebServlet("/StudentLogin")
public class StudentLogin extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try
		{
		   

			DatabaseConfig d= new DatabaseConfig();
		

		String user=request.getParameter("user");
		String pass=request.getParameter("pass");

		
		ResultSet rs=d.logincheck(user, pass);
		if (rs != null && rs.next()) {

		    HttpSession s = request.getSession();

		    s.setAttribute("user", rs.getString("sname"));

		    response.sendRedirect("studentdashboard.jsp");

		} else {

		    response.sendRedirect("studentDAO.jsp");
		}
		}catch(Exception r) {
			  r.printStackTrace();
	            response.setContentType("text/html");
	            response.getWriter().println("Login Error: " + r.getMessage());
		}
	}
	


}