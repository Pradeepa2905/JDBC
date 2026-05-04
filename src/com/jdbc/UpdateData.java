package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class UpdateData {
	public static void main(String[] args) {
		
		
		Scanner sc=new Scanner(System.in);
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Loaded");
			
			String url="jdbc:mysql://localhost:3306/practice_jdbc";
			String usn="root";
			String pass="Root";
			Connection con = DriverManager.getConnection(url,usn,pass);
			System.out.println("Connection established");
			String q="update studentsdata set name=? where name=?";
			PreparedStatement pstmt = con.prepareStatement(q);
			String newname=sc.next();
			String oldname=sc.next();
			
			pstmt.setString(1, newname);
			pstmt.setString(2, oldname);
			int executeUpdate = pstmt.executeUpdate();
			
			System.out.println(executeUpdate);
		}
		catch(ClassNotFoundException e){
			System.out.println("Driver not loaded");
		}
		catch(SQLException e)
		{
			e.printStackTrace();
			System.out.println("Not Connected");
		}
	}
}
