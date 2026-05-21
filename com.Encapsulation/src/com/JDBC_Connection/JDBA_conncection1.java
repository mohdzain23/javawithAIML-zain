package com.JDBC_Connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBA_conncection1 {
public static void main(String[] args) {
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url="jdbc:mysql://localhost:3306/college_db";
		String user ="root";
		String password="Pratik@123";
		Connection connection =
DriverManager.getConnection(url,user,password);
		
		System.out.println("Connection Successful !!!");
		System.out.println(connection.getCatalog());
		
	}catch(Exception e) {
		e.printStackTrace();
	}
}
}