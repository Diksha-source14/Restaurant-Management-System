package com.JdbcConnection;

import java.sql.Connection;
import java.sql.DriverManager;

public class JdbcUtil {
	
	public static final String url = "jdbc:mysql://localhost:3306/restaurant";
	public static final String username = "root";
	public static final String password = "Avinash@1425";

	public static Connection createConnection() {
		
		Connection con = null;
	
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			con = DriverManager.getConnection(url , username, password );
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return con;
	}
}
