package com.jdbc;

import java.sql.*;

public class ConnectionFactory {
	
	public Connection conn;
	public Statement stmt;
	
	public ConnectionFactory(){
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotelmanagementsystem", "root","Aditya@sql0");
			
			stmt = conn.createStatement();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
	}
}
