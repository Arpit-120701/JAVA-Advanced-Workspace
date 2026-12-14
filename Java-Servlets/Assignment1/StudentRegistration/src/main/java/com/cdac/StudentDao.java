package com.cdac;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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
	
	public List<Student> getAllStudents() throws SQLException
	{
		List<Student> list = new ArrayList<>();
		
		String sql ="Select * from studentmarks";
		
		PreparedStatement pmt = con.prepareStatement(sql);
		
		ResultSet rs  = pmt.executeQuery();
		
		while(rs.next()) 
		{
			Student s  = new Student();
			s.setId(rs.getInt("Student_id"));
			s.setName(rs.getString("Student_name"));
			s.setCourse(rs.getString("Course"));
			s.setMarks(rs.getInt("Marks"));
			
			list.add(s);
			
		}
		
		rs.close();
		pmt.close();
		con.close();
		
		return list;
		
	}


	
	

}
