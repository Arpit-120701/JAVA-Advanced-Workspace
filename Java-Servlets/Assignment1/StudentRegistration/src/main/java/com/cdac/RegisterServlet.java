package com.cdac;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.catalina.connector.Response;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet{
	
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		

int sid = Integer.parseInt(request.getParameter("sid"));
String name = request.getParameter("name");
String course = request.getParameter("course");
int marks =  Integer.parseInt( request.getParameter("marks"));
		
		Student s = new Student();
		s.setId(sid);
		s.setName(name);
		s.setCourse(course);
		s.setMarks(marks);
		try {
			StudentDao ado = new StudentDao();
			ado.insertStudent(s);
			response.sendRedirect("success.jsp");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			out.println("<h2>Registration Failed!</h2>");
            out.println("<p>Error: " + e.getMessage() + "</p>");
		}
		
		
		
		
	}
	
	public void doGet(HttpServletRequest Request, HttpServletResponse response) throws IOException
	{
		
		try
		{
			StudentDao ado = new StudentDao();
			List<Student> list =  ado.getAllStudents();
			Request.setAttribute("students", list);
			Request.getRequestDispatcher("viewstudents.jsp").forward(Request, response);
		}
		catch( Exception e)
		{

			e.printStackTrace();
			response.getWriter().println(
	                "Unable to fetch students: " + e.getMessage());
		}
			
		}
}
