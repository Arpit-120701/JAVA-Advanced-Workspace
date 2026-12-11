package com.welcome;


import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Welcome")
public class Welcome extends HttpServlet {
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException
	{
		
		response.setContentType("Text/Html");
		
		PrintWriter out = response.getWriter();
		
		out.println("<Html");
		out.println("<body>");
		out.println("<h1> Welcome Home !! <h1>");
		out.println("</body>");
		out.println("</html>");
		
		
	}


}
