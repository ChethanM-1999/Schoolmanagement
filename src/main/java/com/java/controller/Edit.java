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

@WebServlet("/submit")

public class Edit extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String id=req.getParameter("id");
		String name=req.getParameter("name");
		String age=req.getParameter("age");
		String gender=req.getParameter("gender");
		
		int idd=Integer.parseInt(id);
		int agee=Integer.parseInt(age);
		
		Student st=new Student(idd,name,agee,gender);
		Studentservice s=new Studentservice();
		int res=s.update(st);
		if(res!=0)
		{
			RequestDispatcher dis=req.getRequestDispatcher("welcome.html");
			dis.forward(req, resp);
		}
		else {
			PrintWriter pr=resp.getWriter();
			pr.print("<h1>Data Not updated</h1>");
		}
	}
}
