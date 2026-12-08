package EmpSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class EmployeeManagement {
	
	Scanner sc  = new Scanner(System.in);
	
	public void InsertNewEmployees() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/companydb",   "root","root");
		
		String q= "Insert into EmployeeDetails values(?, ?, ?,?)";
		
		PreparedStatement pmt = con.prepareStatement(q);
		
		System.out.println("Enter Employee ID :");
		int empid = sc.nextInt();
		
		System.out.println("Enter Employee name :");
		String empname = sc.next();
		
		System.out.println("Enter Department :");
		String dept = sc.next();
		
		System.out.println("Enter Salary :");
		int sal= sc.nextInt();
		
		pmt.setInt(1, empid);
		pmt.setString(2, empname);
		pmt.setString(3, dept);
		pmt.setInt(4,  sal);
		int rows = pmt.executeUpdate();
		if(rows> 0)
		{
			System.out.println(rows + "Inserted successfully ");
		}
		
	} 
	
	public void UpdateNewEmployee() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/companydb",   "root","root");
		String query = "Update EmployeeDetails SET  Employee_name = ?, Department =?, Salary = ? WHERE Employee_id = ?";
		PreparedStatement pms =  con.prepareStatement(query);
		
		System.out.println("Enter Employee ID to update :");
		int uid  = sc.nextInt();
		
		System.out.println("Enter Updated Employee name :");
		String nempname = sc.next();
		
		System.out.println("Enter Updated Department :");
		String ndept = sc.next();
		
		System.out.println("Enter Updated Salary :");
		int nsal= sc.nextInt();
		
		pms.setString(1, nempname);
		pms.setString(2, ndept);
		pms.setInt(3, nsal);
		pms.setInt(4,  uid);
		
		int row = pms.executeUpdate();
		
		if(row > 0)
		{
			System.out.println(row + "Record Updated !!");
		}
		con.close();

	}
	
	public void deleteEmployee() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/companydb",   "root","root");
		String query = "Delete FROM EmployeeDetails WHERE Employee_id = ?";
		PreparedStatement pmt = con.prepareStatement(query);
		System.out.println("Enter Employee ID to delete :");
		int delEmp = sc.nextInt();
		pmt.setInt(1, delEmp);
		int row = pmt.executeUpdate();
		if(row > 0)
		{
			System.out.println("Record Deleted !!");
		}
	}
	
	public void displayEmployee() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/companydb",   "root","root");
		String query = "SELECT * FROM EmployeeDetails WHERE Employee_id = ?";
		PreparedStatement pmt = con.prepareStatement(query);
		System.out.println("Enter Employee ID :");
		int eid = sc.nextInt();
		pmt.setInt(1, eid); 
		ResultSet rs = pmt.executeQuery();
		while(rs.next())
		{
			System.out.println(rs.getInt(1));
			System.out.println(rs.getString(2));
			System.out.println(rs.getString(3));
			System.out.println(rs.getInt(4));
		}
		con.close();
		
		
	}

}
