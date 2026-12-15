package main.webapp;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalTime;

public class Bookings 
{
	public int customerId;
	public String customerName;
	public Long mobileNumber;
	public String movieName;  
	public LocalDate  showDate;
	public LocalTime showTime;
	public int noOfSeats;
	public String seatCategory;
	
	public Bookings() {};
	
	public Bookings(int customerId, String customerName, Long mobileNumber, String movieName, LocalDate showDate,
			LocalTime showTime, int noOfSeats, String seatCategory) {
		super();
		this.customerId = customerId;
		this.customerName = customerName;
		this.mobileNumber = mobileNumber;
		this.movieName = movieName;
		this.showDate = showDate;
		this.showTime = showTime;
		this.noOfSeats = noOfSeats;
		this.seatCategory = seatCategory;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public Long getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(Long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getMovieName() {
		return movieName;
	}

	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}

	public LocalDate getShowDate() {
		return showDate;
	}

	public void setShowDate(LocalDate showDate) {
		this.showDate = showDate;
	}

	public LocalTime getShowTime() {
		return showTime;
	}

	public void setShowTime(LocalTime showTime) {
		this.showTime = showTime;
	}

	public int getNoOfSeats() {
		return noOfSeats;
	}

	public void setNoOfSeats(int noOfSeats) {
		this.noOfSeats = noOfSeats;
	}

	public String getSeatCategory() {
		return seatCategory;
	}

	public void setSeatCategory(String seatCategory) {
		this.seatCategory = seatCategory;
	}
	

}
