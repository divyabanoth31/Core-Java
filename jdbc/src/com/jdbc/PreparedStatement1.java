package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PreparedStatement1 {

	public void insertData() {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "divya@12");

			PreparedStatement ps = con.prepareStatement("Insert into student values(?,?,?,?)");

			ps.setInt(1, 4);
			ps.setString(2, "Madavi");
			ps.setInt(3, 100);
			ps.setInt(4, 21);

			int n = ps.executeUpdate();

			if (n > 0) {
				System.out.println(n);
			} else {
				System.out.println("Invalid");
			}

		} catch (Exception e) {
			System.out.println(e);
		}

	}

	public void retriveData() {

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "divya@12");

			String str = "Select * from Student";
			PreparedStatement ps = con.prepareStatement(str);

			ResultSet rs = ps.executeQuery(str);

			while (rs.next()) {

				System.out.println(rs.getInt(1) + ":" + rs.getString(2) + ":" + rs.getInt(3));

			}

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public void delateData(int id) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "divya@12");

			String delete = "delete from student where sno = ?";
			PreparedStatement ps = con.prepareStatement(delete);

			ps.setInt(1, id);

			int n = ps.executeUpdate();
			System.out.println(n);

		} catch (Exception e) {
			System.out.println(e);

		}
	}

	public void upadateData() {

		try {
			
			int id = 2;
			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "divya@12");

			String update = "update student set smarks = ? where sno = ?";

			PreparedStatement ps = con.prepareStatement(update);
			ps.setInt(1, 99);
			ps.setInt(2, id);

			int n = ps.executeUpdate();
			System.out.println(n);

		} catch (Exception e) {
			System.out.println(e);
		}
	}

}
