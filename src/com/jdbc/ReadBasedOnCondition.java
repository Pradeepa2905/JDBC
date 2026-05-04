package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ReadBasedOnCondition {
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
		String s="select * from studentsdata where id=?";
		PreparedStatement pstmt = con.prepareStatement(s);
		int newid=sc.nextInt();
		pstmt.setInt(1, newid);
		ResultSet res = pstmt.executeQuery();
		while(res.next()!=false)
		{
			int id=res.getInt(1);
			String name=res.getString(2);
			int age=res.getInt(3);
			int marks=res.getInt(4);
			System.out.println(id+" "+name+" "+age+" "+marks);
		}
		System.out.println("displayed");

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
