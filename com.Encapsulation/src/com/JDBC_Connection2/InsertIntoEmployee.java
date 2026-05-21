package com.JDBC_Connection2;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertIntoEmployee {
	
	private static void InsertIntoEmployees(String name,String dept,double salary) {
		String sql = "INSERT INTO employees(name, department, salary) VALUES ('"
	            + name + "', '"
	            + dept + "', "
	            + salary + ")";
		try (Connection conn =DBConnection.getConnection();
				Statement st=conn.createStatement()){
					int rows = st.executeUpdate(sql);
					System.out.println(rows+"is effected");
				}catch(Exception e) {
					e.printStackTrace();
				}
			
		}
	
	public static void main(String[] args) {
		InsertIntoEmployees("zain","IT",30000);
		
		
	}

}
