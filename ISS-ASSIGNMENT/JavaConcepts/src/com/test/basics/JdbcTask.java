package com.test.basics;
import java.sql.*;

public class JdbcTask {
    public static void main(String[] args) {
        System.out.println("--- TASK 11: JDBC TEST ---");
        try {
            // 1. Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // 2. Establish Connection
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/login_db", "root", "pari#1234");
            
            System.out.println("Connected to MySQL successfully!");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}