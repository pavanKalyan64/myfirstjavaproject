package com.ExceptionHandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectDatBase {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		System.out.println("Main Method Stared");

		// step 1 Loading The Driver Class
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Loading Driver Class successfully");
		// step2 Establish Connect
	
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student", "root", "root");
		System.out.println("Connection SuccessFully");
		// step 3 Create Statement

		Statement st = con.createStatement();
		System.out.println("Create Satement Successfully");

		// step 4 Result

		ResultSet rs = st.executeQuery("select * from data");

		while (rs.next()) {
			System.out.println(rs.getInt(1));
			System.out.println(rs.getString(2));
			System.out.println(rs.getInt(3));
			System.out.println("--------------------------------");
		}
		// step5 close

		con.close();

	}

}
