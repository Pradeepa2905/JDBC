package com.jdbc;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class InsertData {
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
			
			//String q="insert into studentsdata (id,name,age,marks) values (101,'benten',45,78)";
			
			//Statement stmt = con.createStatement();
			//stmt.executeUpdate(q);
			String q="insert into studentsdata (id,name,age,marks) values (?,?,?,?)";
			PreparedStatement pstmt = con.prepareStatement(q);
			con.setAutoCommit(false);
			int n=sc.nextInt();
			for(int i=1;i<=n;i++)
			{
				int newid=sc.nextInt();
				String newname=sc.next();
				int newage=sc.nextInt();
				int newmarks=sc.nextInt();
				pstmt.setInt(1,newid);
				pstmt.setString(2, newname);
				pstmt.setInt(3, newage);
				pstmt.setInt(4, newmarks);
				pstmt.execute();
			}
			
			con.commit();
			
			System.out.println("inserted");
			
			
			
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
