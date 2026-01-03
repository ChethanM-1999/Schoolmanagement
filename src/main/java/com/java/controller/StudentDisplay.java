package com.java.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.java.entity.Student;
import com.java.service.Studentservice;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/display")
public class StudentDisplay extends HttpServlet{
	 @Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		        Studentservice s=new Studentservice();
		       List<Student> stu= s.getall();
		       PrintWriter pr=resp.getWriter();
		       pr.print("<!DOCTYPE html>\r\n"
		                + "<html>\r\n"
		                + "<head>\r\n"
		                + "    <meta charset=\"UTF-8\">\r\n"
		                + "    <title>Student Table</title>\r\n"
		                + "    <style>\r\n"
		                + "        table {\r\n"
		                + "            width: 80%;\r\n"
		                + "            border-collapse: collapse;\r\n"
		                + "            margin: 20px auto;\r\n"
		                + "        }\r\n"
		                + "        th, td {\r\n"
		                + "            padding: 10px;\r\n"
		                + "            border: 1px solid #ddd;\r\n"
		                + "            text-align: center;\r\n"
		                + "        }\r\n"
		                + "        .link-edit {\r\n"
		                + "            color: white;\r\n"
		                + "            background-color: #28a745;\r\n"
		                + "            padding: 5px 10px;\r\n"
		                + "            text-decoration: none;\r\n"
		                + "            border-radius: 4px;\r\n"
		                + "        }\r\n"
		                + "        .link-edit:hover {\r\n"
		                + "            background-color: #218838;\r\n"
		                + "        }\r\n"
		                + "        .link-delete {\r\n"
		                + "            color: white;\r\n"
		                + "            background-color: #dc3545;\r\n"
		                + "            padding: 5px 10px;\r\n"
		                + "            text-decoration: none;\r\n"
		                + "            border-radius: 4px;\r\n"
		                + "        }\r\n"
		                + "        .link-delete:hover {\r\n"
		                + "            background-color: #c82333;\r\n"
		                + "        }\r\n"
		                + "        h1 {\r\n"
		                + "            text-align: center;\r\n"               
		                + "        }\r\n"

		                + "    </style>\r\n"
		                + "</head>\r\n"

					        + "<body>\r\n"
					        + "    <div class=\"container\">\r\n"
					        + "        <h1>Studnet Table</h1>\r\n"
					        + "        <table>\r\n"
					        + "            <thead>\r\n"
					        + "                <tr>\r\n"
					        + "                    <th>ID</th>\r\n"
					        + "                    <th>Name</th>\r\n"
					        + "                    <th>Age</th>\r\n"
					        + "                    <th>Gender</th>\r\n"
					        + "                    <th>Actions</th>\r\n"
					        + "                </tr>\r\n"
					        + "            </thead>\r\n"
					        + "            <tbody>");


			for (Student student : stu) {
				int id=student.getId();
				String name=student.getName();
				int age=student.getAge();
				String gender=student.getGender();
				
				 pr.print("<tr>\r\n"
			             + "    <td>" + id + "</td>\r\n"
			             + "    <td>" + name + "</td>\r\n"
			             + "    <td>" + age + "</td>\r\n"
			             + "    <td>" + gender + "</td>\r\n"
			             + "    <td>\r\n"
			             + "        <a href="+"edit.html"+">edit</a>\r\n"
			             + "        <a href="+"delete.html"+">delete</a.servlet.RequestDispatcher>");
	}
	}
	}

