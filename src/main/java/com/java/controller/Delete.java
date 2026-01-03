package com.java.controller;

import java.io.IOException;

import com.java.service.Studentservice;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/delete")
public class Delete  extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String ids = req.getParameter("id");
		int id = Integer.parseInt(ids);
		
		Studentservice service = new Studentservice();
		
		int res = service.delete(id);
		if(res!= 0) {
			RequestDispatcher rsdp = req.getRequestDispatcher("welcome.html");
			rsdp.include(req ,resp);
		}
	}

}
