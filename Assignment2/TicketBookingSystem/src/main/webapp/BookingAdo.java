package main.webapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookingAdo {
	
	Connection connection;
	PreparedStatement pmt;
	ResultSet rs;
	
	public BookingAdo() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/Ticket_Booking", "root", "root");	
	}
	
	public boolean addBooking(Bookings b) throws SQLException
	{
		String query ="INSERT INTO booking_info (customerId, customerName, mobileNo , movieName, showDate, showTime , noOfSeats ,seatCategory ) values (?,?,?,?,?,?,?,?)";
		pmt = connection.prepareStatement(query);
		pmt.setInt(1,  b.getCustomerId());
		pmt.setString(2, b.getCustomerName());
		pmt.setLong(3, b.getMobileNumber());
pmt.setString(4, b.getMovieName());
		pmt.setObject(5, b.getShowDate());
		pmt.setObject(6,  b.getShowTime());
		pmt.setInt(7, b.getNoOfSeats());
		pmt.setString(8, b.getSeatCategory());
		
		return
		pmt.executeUpdate() >0;
	
	}

}
