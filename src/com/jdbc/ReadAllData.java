package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ReadAllData {
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Loaded");
			
			String url="jdbc:mysql://localhost:3306/practice_jdbc";
			String usn="root";
			String pass="Root";
			Connection con = DriverManager.getConnection(url,usn,pass);
			System.out.println("Connection established");
			
			String q="select * from students";
			Statement stmt = con.createStatement();
			ResultSet res = stmt.executeQuery(q);
			System.out.println(res);
			while(res.next() != false)
			{
				int id=res.getInt(1);
				String name=res.getString(2);
				int age=res.getInt(3);
				int marks=res.getInt(4); 
				System.out.println(id+" "+name+" "+age+" "+marks);
				
			}
			
			
			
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
