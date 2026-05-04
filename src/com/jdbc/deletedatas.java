package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class deletedatas {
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
			String q="delete from studentsdata where id=?";
			
			PreparedStatement pstmt = con.prepareStatement(q);
			int id=sc.nextInt();
			pstmt.setInt(1, id);
			boolean execute = pstmt.execute();
			System.out.println(execute);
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
