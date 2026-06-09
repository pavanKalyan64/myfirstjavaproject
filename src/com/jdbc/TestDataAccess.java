package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TestDataAccess {

	public static void main(String[] args) {

		try {

			// Loading Driver
			Class.forName("com.mysql.cj.jdbc.Driver");

			// Connection
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "root");

			System.out.println("Connection Successful");

//			Prepared Statement
//
//            PreparedStatement ps = con.prepareStatement(
//                    "insert into pavan values(?,?,?)");

//            ps.setInt(1, 1);
//            ps.setString(2, "Pavan");
//            ps.setInt(3, 95);

//            int rows = ps.executeUpdate();
//
//            System.out.println(rows + " row inserted");

			PreparedStatement ps = con.prepareStatement("Select*from pavan");

			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				System.out.println(rs.getInt(1) + "_" + rs.getString(2) + "_" + rs.getInt(3));
			}

		} catch (Exception e) {
			System.out.println(e);
		}
	}
}