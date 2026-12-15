package main.webapp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet
{
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException
	{
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
		
		int customerId= Integer.parseInt( req.getParameter("customerId"));
		String customerName = req.getParameter("customerName");
		String movieName = req.getParameter("movieName");
		Long mobileNo = Long.parseLong(req.getParameter("mobileNo"));
		LocalDate showDate = LocalDate.parse(req.getParameter("showDate"));
LocalTime showTime= LocalTime.parse(req.getParameter("showTime"));
int noOfSeats =Integer.parseInt( req.getParameter("noOfSeats"));
String seatCategory = req.getParameter("seatCategory");

		try
		{
			Bookings b = new Bookings();
			
			b.setCustomerId(customerId);
		    b.setCustomerName(customerName);
		    b.setMobileNumber(mobileNo);
		    b.setMovieName(movieName);
		    b.setShowDate(showDate);
		    b.setShowTime(showTime);
		    b.setNoOfSeats(noOfSeats);
		    b.setSeatCategory(seatCategory);
		    
			BookingAdo bd = new BookingAdo();
			bd.addBooking(b);
			res.sendRedirect("success.jsp");
		}
		catch (SQLException | ClassNotFoundException e)
		{
			e.printStackTrace();
			out.println("<h2>Registration Failed!</h2>");
            out.println("<p>Error: " + e.getMessage() + "</p>");
		} 
		
	}

}
