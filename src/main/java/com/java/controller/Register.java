package com.java.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.java.entity.Student;
import com.java.service.Studentservice;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/register")
public class Register extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id=Integer.parseInt(req.getParameter("id"));
		String name=req.getParameter("name");
		int age=Integer.parseInt(req.getParameter("age"));
		String gender=req.getParameter("gender");
		Student s=new Student();
		s.setId(id);
		s.setName(name);
		s.setAge(age);
		s.setGender(gender);
		
		Studentservice st=new Studentservice();
		int res=st.save(s);
		if(res!=0)
		{
			RequestDispatcher dis=req.getRequestDispatcher("welcome.html");
			dis.forward(req, resp);
		}
		else
		{
			PrintWriter ps=resp.getWriter();
			ps.print("<h1>DATA NOT STORED</h1>");
		}
	
	}

}
