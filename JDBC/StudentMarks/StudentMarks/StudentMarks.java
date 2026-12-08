package StudentMarks;

public class StudentMarks {

	public static void Main(String[] args) {
		
		Class.forName("com.mysql.cj.jdbc.Driver")
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/companydb", "root", "root");
		CallableStatement csmt = con.prepareCall("{Call getStudentDetails(?)}")
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student ID :");
		int sid = sc.nextInt();
		csmt.setInt(1, sid);
		ResultSet rs = rs.execute();

	}

}
