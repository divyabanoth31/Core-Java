package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertTheData {
	
  public static void main(String[] args) throws ClassNotFoundException, SQLException {
	  
	  // load the driver
	  
	  Class.forName("com.mysql.cj.jdbc.Driver");
	  
	  
	  // establish the connection
	  
	  Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","divya@12");
	  
	  // create the statement
	  
	  Statement st = con.createStatement();
	  
	  int result = st.executeUpdate("INSERT INTO student VALUES (3, 'Yamuna', 99, 22)");
	  
	  if(result > 0) {
		  System.out.println(result);
		  
	  }else {
		  System.out.println("Invalid data");
	  }
	
	
}
	

	
	

}
