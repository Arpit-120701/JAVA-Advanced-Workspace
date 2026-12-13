package com.course;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet ("/enrol")
public class CourseEnrollment extends HttpServlet
{
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		response.setContentType("text/Html");
		
		PrintWriter out = response.getWriter();
		
		String name = request.getParameter("studentname");
		String regid = request.getParameter("studentregid");
		String email = request.getParameter("email");
		String course = request.getParameter("course");
		String number = request.getParameter("number");
		String mode = request.getParameter("mode");
		String timeslot= request.getParameter("timeslot");
		
		out.println("<html>");
		out.println("<body>");
		out.println("<hr/>");
		out.println("<h1> STUDENT DETAILS </h1>");
		out.println("<br />");
		out.println("<p>Student Name :" + name + "</p>");
		out.println("<p>Student Reg.ID :" + regid + "</p>");
		out.println("<p>Student Email :" + email + "</p>");
		out.println("<p>Selected Course :" + course + "</p>");
		out.println("<p>Mobile Number :" + number + "</p>");
		out.println("<p>Study Mode :" + mode + "</p>");
		out.println("<p>Time Slot :" + timeslot + "</p>");
		out.println("<hr />");
		out.println("</body>");
		out.println("</html>");
				
		
}

}
