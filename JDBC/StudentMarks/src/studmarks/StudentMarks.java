package studmarks;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentMarks {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/companydb", "root", "root");
		
		CallableStatement csmt = con.prepareCall("{Call getStudentDetails(?)}");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Student ID :");
		
		int sid = sc.nextInt();
		
		csmt.setInt(1, sid);
		
		ResultSet rs = csmt.executeQuery();
		
		while(rs.next())
		{
			System.out.println("Student ID :" + rs.getInt(1));
			System.out.println("Student Name:" + rs.getString(2));
			System.out.println("Student Course :" + rs.getString(3));
			System.out.println("Student Marks :" + rs.getInt(4));
		}

	}

}




		


