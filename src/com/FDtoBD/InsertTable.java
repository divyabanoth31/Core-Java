package com.FDtoBD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertTable {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		// load the driver class
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		// establish the connection:		
		Connection c = DriverManager.getConnection("jdbc:mysql://localhost/spdata","root","divya@12");
		
		// create the statement:
		
		Statement s = c.createStatement();
		
		// Insert into tables:
		
		String insert = "insert into employee79(eid,age,city,ename,salary,state)"+ "values(8,22,'Nizamada','Rishi',4200.0,'Telangana')";
		
		int insertRow = s.executeUpdate(insert);
		System.out.println(insertRow);
		

	}

	
	}


