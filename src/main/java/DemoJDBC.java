import java.sql.*;

public class DemoJDBC {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		/*
		 * 1. Import the package. 2. Load and register 3. Create the connection. 4.
		 * Create the statement. 5. Execute the statement. 6. Process the results. 7.
		 * Close.
		 */

		String url = "jdbc:postgresql://localhost:5432/demo";
		String userName = "postgres";
		String pwd = "test@123";
		// String query = "SELECT * FROM student";
		// String query = "insert into student values (7, 'F', 350)";
		// String query = "update student set sname='Z' where sid = 4";
		String query = "delete from student where sid = 5";

		Class.forName("org.postgresql.Driver");
		System.out.println("Step 2 executed. Loaded the driver.");

		Connection conn = DriverManager.getConnection(url, userName, pwd);
		System.out.println("Step 3 executed. Connection has been established.");

		Statement statement = conn.createStatement();
		System.out.println("Step 4 executed. Statement has been executed.");

		/*
		 * ResultSet rs = statement.executeQuery(query);
		 * System.out.println("Step 5 executed. SQL Query executed.");
		 * 
		 * //System.out.println(rs.next()); //String name = rs.getString(1);
		 * //System.out.println("Name of the student is: " + name);
		 * //System.out.println("Step 6 executed. Process the result");
		 * 
		 * while(rs.next()) { System.out.print(rs.getInt(1)+" : ");
		 * System.out.print(rs.getString(2)+" : "); System.out.println(rs.getInt(3)); }
		 */

		// Boolean status = statement.execute(query);
		// System.out.println(status);

		statement.execute(query);

		conn.close();
		System.out.println("Step 7 executed. Connection closed.");

	}

}
