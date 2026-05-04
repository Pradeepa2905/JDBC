package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Metadata {
public static void main(String[] args) {
		
		
		//Scanner sc=new Scanner(System.in);
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Loaded");
			
			String url="jdbc:mysql://localhost:3306/practice_jdbc";
			String usn="root";
			String pass="Root";
			Connection con = DriverManager.getConnection(url,usn,pass);
			System.out.println("Connection established");
			String q="select * from studentsdata";
			
			Statement stmt = con.createStatement();
			ResultSet res = stmt.executeQuery(q);
			ResultSetMetaData metaData = res.getMetaData();
			int columnCount = metaData.getColumnCount();
			String columnTypeName = metaData.getColumnTypeName(3);
			System.out.println(columnCount);
			System.out.println(columnTypeName);
//			for(int i=1;i<=metaData.getColumnCount();i++)
//			{
//				System.out.println(metaData.getColumnTypeName(i));
//			}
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
