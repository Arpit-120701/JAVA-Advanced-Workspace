package EmpSystem;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class EmpMgmtSystemMain {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		EmployeeManagement em = new EmployeeManagement();
		int option;
		do {
			System.out.println("=========Employee Management System==========");
			System.out.println("Select Below options-----");
			System.out.println("1. Insert New Employee");
			System.out.println("2. Update Existing Employee");
			System.out.println("3. Delete Employee");
			System.out.println("4.Search Employee");
			System.out.println("5. Exit");
			System.out.println("Enter Choice");
			Scanner sc = new Scanner(System.in);
			 option = sc.nextInt();
			
			switch(option)
			{
			case 1:
				em.InsertNewEmployees();
				break;
			case 2:
				em.UpdateNewEmployee();
				break;
			case 3:
				em.deleteEmployee();
			    break;
			case 4:
				em.displayEmployee();
			case 5:
				System.out.println("Exit !!");
				break;
			default:
				System.out.println("Invalid Choice !!");
			}
		} while(option != 6);
		
	//	em.InsertNewEmployees();
//		
		
	}

}
