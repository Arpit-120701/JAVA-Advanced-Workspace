package com.registration;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class EmployeeRegistration extends HttpServlet
{
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		response.setContentType("Text/html");
		
		String id = request.getParameter("empid");
		String name = request.getParameter("empname");
		String dept = request.getParameter("dept");
		String gender = request.getParameter("gender");
		String email = request.getParameter("email");
		
		PrintWriter out = response.getWriter();
		
		out.println("<Html>");
		out.println("<body>");
		out.println("<h1> Registration Sucessfull !!</h1>");
		out.println("<br /> <br />");
		out.println("<h3> Employee Details </h3><br/>");
		out.println("<hr />");
		out.println("<h3> Employee ID :" + id + "</h3><br/>");
		out.println("<h3> Employee Name :" + name + "</h3><br/>");
		out.println("<h3> Alloted Department :" + dept + "</h3><br/>");
		out.println("<h3> Gender :" + gender + "</h3><br/>");
		out.println("<h3> Eamil :" + email + "</h3><br/>");
		out.println("</body>");
		out.println("</html");
		
		
		
	}
	
}