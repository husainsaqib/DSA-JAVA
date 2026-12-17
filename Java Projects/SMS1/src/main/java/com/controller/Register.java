package com.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.db.DatabaseConfig;

/**
 * Servlet implementation class Register
 */
@WebServlet("/Register")
public class Register extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try
		{
			DatabaseConfig d= new DatabaseConfig();
	 
		

		String user=request.getParameter("user");
		String pass=request.getParameter("pass");
		d.insertdata(user, pass);
		
			//page Navigation
			RequestDispatcher rd = request.getRequestDispatcher("studentDAO.jsp");
			rd.forward(request, response);
		
			
		
	}
		catch(Exception e) {}

	}
}



