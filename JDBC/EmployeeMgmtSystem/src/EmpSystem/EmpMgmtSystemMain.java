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
		
	//	em.InsertNewEmployees();
//		em.UpdateNewEmployee();
		em.deleteEmployee();

	}

}
