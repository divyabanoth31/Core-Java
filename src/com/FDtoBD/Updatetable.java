package com.FDtoBD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Updatetable {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		// load the driver
		
				Class.forName("com.mysql.cj.jdbc.Driver");
				
				// establish the connection
				
				Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/spdata","root","divya@12");
				
				
				// Create a Statement
				
				Statement st = con.createStatement();
				
				// update 
				String update = "update employee79 set salary = 50000 where eid=6";
				
				int updateRow = st.executeUpdate(update);
				System.out.println(updateRow + "upadated");


	}

}
