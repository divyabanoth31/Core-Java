package com.CheckedException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectingJDBC {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		System.out.println("Main method started");

		// here it is in class level when we try to access we get null pointer
		// exception. so we use not null in finnally
		Connection con = null;
		ResultSet rs = null;
		Statement st = null;

		try {
			// load the driver class

			Class.forName("com.mysql.cj.jdbc.Driver");

			// establish the connection:
			// getConnection(url,username,password)

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/spdata", "root", "divya@12");

			// Create a statement object

			st = con.createStatement();

			// create a Result set

			String sql = "select * from employee79";
			rs = st.executeQuery(sql);

			while (rs.next()) {
				System.out.println(rs.getInt(1));
				System.out.println(rs.getInt(2));
				System.out.println(rs.getString(3));
				System.out.println(rs.getString(4));
				System.out.println(rs.getDouble(5));
				System.out.println(rs.getString(6));
				System.out.println("-------------------------------------------");
			}
		}
		// closing
		finally {
			if (rs != null) {
				rs.close();
			} 
			if (con != null) {
				con.close();
			}
			if (st != null) {
				st.close();
			}
		}
	}

}
