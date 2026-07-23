package com.bank;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	
	private static final String URL="jdbc:mysql://localhost:3306/bank_db";
	private static final String UNM="root";
	private static final String PWD="root";
	
	public static Connection getConn() throws Exception{
		Class.forName("com.mysql.cj.jdbc.Driver");
		return DriverManager.getConnection(URL,UNM,PWD);
	}
}
