package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ReadAllDatas {
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("driver loaded");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/practice_jdbc","root","Root");
			System.out.println("connected");
			String q="select * from studentsdata";
			Statement stmt = con.createStatement();
			ResultSet res = stmt.executeQuery(q);
			
			while(res.next()!=false)
			{
				int id=res.getInt(1);
				String name=res.getString(2);
				int age=res.getInt(3);
				int marks=res.getInt(4);
				System.out.println(id+" "+name+" "+age+" "+marks);
			}
			System.out.println("printed");
			
		}
		catch(ClassNotFoundException e)
		{
			System.out.println("not loaded");
		}
		catch(SQLException e)
		{
			System.out.println("not connected");
		}
		
	}

}
