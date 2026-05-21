package com.JDBC_Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class JDBA_conncection3 {
    public static void main(String[] args) {

        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Database Connection
            String url = "jdbc:mysql://localhost:3306/company";
            String user = "root";
            String password = "zain@54321";

            Connection connection = DriverManager.getConnection(url, user, password);

            System.out.println("Connection successful");
            System.out.println(connection.getCatalog());

            // Create Statement
            Statement st = connection.createStatement();

            // SQL Query
            String sql = "CREATE TABLE employee1 ("
                    + "id INT PRIMARY KEY AUTO_INCREMENT, "
                    + "name VARCHAR(20), "
                    + "department VARCHAR(20), "
                    + "salary DOUBLE)";

            // Execute Query
            st.execute(sql);

            System.out.println("Table created successfully");

            // Close Resources
            st.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}