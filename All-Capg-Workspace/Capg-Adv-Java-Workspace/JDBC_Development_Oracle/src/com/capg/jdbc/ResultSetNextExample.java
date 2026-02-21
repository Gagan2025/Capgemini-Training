package com.capg.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class ResultSetNextExample {
    public static void main(String[] args) {

        String driver = "oracle.jdbc.driver.OracleDriver";
        String url = "jdbc:oracle:thin:@localhost:1521:XE";
        String userName = "capgdb";
        String password = "capgdb";

        try {
        	
            Class.forName(driver);
            try (Connection conn = DriverManager.getConnection(url, userName, password);
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT * FROM Employeeinfo1")) {

                while (rs.next()) {
                    System.out.println("Employee No. : " + rs.getInt(1));
                    System.out.println("Employee Name : " + rs.getString("ename"));
                    System.out.println("Employee Salary : " + rs.getInt(3));
                    System.out.println("---------------------------");
                }

            } catch (SQLException s) {
                System.out.println("SQL Error: " + s.getMessage());
            }

        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found: " + e.getMessage());
        }
    }
}