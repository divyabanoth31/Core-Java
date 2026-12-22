package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class RetriveTheData {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","divya@12");
		
		Statement st = con.createStatement();
		
		String str = "Select * from Student";
		
		ResultSet rs = st.executeQuery(str);
		
		while(rs.next()) {
//			System.out.println(rs.getInt(1));
//			System.out.println(rs.getString(2));
//			System.out.println(rs.getInt(3));
			
			System.out.println(rs.getInt(1) + ":" + rs.getString(2) +  ":" + rs.getInt(3) );
			
		}
		
		rs.close();
		st.close();
		con.close();
		

	}

}
