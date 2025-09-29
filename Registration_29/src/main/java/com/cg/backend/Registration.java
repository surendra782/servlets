package com.cg.backend;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/submitForm")
public class Registration extends HttpServlet  {

	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
	
		String name =req.getParameter("name1");
		String email =req.getParameter("email1");
		String paswd = req.getParameter("password1");
		System.out.println("name is :"+name);
		System.out.println("email is "+email);
		System.out.println("pass is "+paswd);

		PrintWriter out= resp.getWriter();
		out.println("name is :"+name);

		out.println("email is :"+email);
        out.println("pass is :"+paswd);

         out.println("done successfully");
		
		
		
	}
}
