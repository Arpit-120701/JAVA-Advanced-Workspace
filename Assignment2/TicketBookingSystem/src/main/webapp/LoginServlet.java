package main.webapp;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet ("/login")
public class LoginServlet extends HttpServlet {
	
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		String username= request.getParameter("username");
		String password = request.getParameter("password");
		
		if(password.equals("arpi123") && username.equals("admin"))
		{
			response.sendRedirect("Register.html");
		}
		else
		{
			out.println("<h2> Invalid Username and password </h2>");
			out.println("<a href=\"Login.html\"> Login Again ? </a>");
		}
				
	}
}
