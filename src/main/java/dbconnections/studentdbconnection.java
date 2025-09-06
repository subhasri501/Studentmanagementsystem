package dbconnections;

import java.sql.Connection;
import java.sql.DriverManager;

public class studentdbconnection {

	private static final String Driver="com.mysql.cj.jdbc.Driver";
	private static final String Url="jdbc:mysql://localhost:3306/student";
	private static final String Username="root";
	private static final String password="root";
	
	private static Connection conn=null;
	
	public static Connection getconnection() {
		try {
			Class.forName(Driver);
			conn=DriverManager.getConnection(Url, Username, password);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return conn;
	}
}
