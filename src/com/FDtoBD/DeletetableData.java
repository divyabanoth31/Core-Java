package com.FDtoBD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeletetableData {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
	Connection con =	DriverManager.getConnection("jdbc:mysql://localhost:3306/spdata","root","divya@12");
	
	Statement st = con.createStatement();
	
	// Delete
	
	String delete = "delete from employee79 where eid=4";
	
	int deleteRow = st.executeUpdate(delete);
	System.out.println(deleteRow);
		

	}

}
