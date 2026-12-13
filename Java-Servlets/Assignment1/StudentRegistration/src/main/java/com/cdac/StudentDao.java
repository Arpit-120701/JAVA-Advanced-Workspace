package com.cdac;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentDao {
	
	Connection con;
	
	public StudentDao() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/companydb","root","root");
	}
	
	public boolean insertStudent(Student s) throws SQLException
	{
		PreparedStatement pmt = con.prepareStatement( "INSERT INTO studentmarks (student_id, student_name, course, marks) VALUES(?,?,?,?)");
		pmt.setInt(1, s.getId());
		pmt.setString(2, s.getName());
		pmt.setString(3, s.getCourse());
		pmt.setInt(4,  s.getMarks());
		
		return pmt.executeUpdate() > 0; 
		
		
	}
	
	
	

}
