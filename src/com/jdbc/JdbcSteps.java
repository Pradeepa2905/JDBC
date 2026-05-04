package com.jdbc;

import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcSteps {
	
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Loaded");
			
			String url="jdbc:mysql://localhost:3306/practice_jdbc";
			String usn="root";
			String pass="Root";
			DriverManager.getConnection(url,usn,pass);
			System.out.println("Connection established");
		}
		catch(ClassNotFoundException e){
			System.out.println("Driver not loaded");
		}
		catch(SQLException e)
		{
			System.out.println("Not Connected");
		}
	}

}
