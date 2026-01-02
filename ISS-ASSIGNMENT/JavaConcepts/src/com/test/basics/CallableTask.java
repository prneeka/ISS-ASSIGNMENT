package com.test.basics;
import java.sql.*; // Task 11: JDBC requirements

public class CallableTask {
    public static void main(String[] args) {
        // Database credentials
        String url = "jdbc:mysql://localhost:3306/login_db";
        String user = "root";
        String password = "pari#1234";

        try {
            // 1. Load the Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // 2. Establish Connection
            Connection con = DriverManager.getConnection(url, user, password);

            // 3. Prepare the CallableStatement (Task 3)
            // The syntax {call procedure_name(?)} is used for Stored Procedures
            CallableStatement stmt = con.prepareCall("{call GetStudentData(?)}");

            // 4. Set the input parameter (Searching for student with ID 1)
            stmt.setInt(1, 1);

            // 5. Execute the procedure and get results
            ResultSet rs = stmt.executeQuery();

            System.out.println("--- TASK 3: CALLABLE STATEMENT RESULT ---");
            while (rs.next()) {
                System.out.println("Student Name: " + rs.getString("name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Department ID: " + rs.getInt("dept_id"));
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}