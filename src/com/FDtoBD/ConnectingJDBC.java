package com.FDtoBD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectingJDBC {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		// load the driver
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		// establish the connection
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/spdata","root","divya@12");
		
		
		// Create a Statement
		
		Statement st = con.createStatement();
		
		// create a resultset
		
		String sql = "select * from employee79";
		ResultSet rs = st.executeQuery(sql);
		
		
		while(rs.next()) {
			System.out.println(rs.getInt(1));
			System.out.println(rs.getInt(2));
			System.out.println(rs.getString(3));
			System.out.println(rs.getString(4));
			System.out.println(rs.getDouble(5));
			System.out.println(rs.getString(6));
			System.out.println("-------------------------------------------");
		}
		
		// closing 
		
		rs.close();
		st.close();
		con.close();
		}



	}

	
	


