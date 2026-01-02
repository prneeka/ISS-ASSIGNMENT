package com.login.app;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet; 
import javax.servlet.http.*;

@WebServlet("/LoginServlet") 

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("uEmail");
        String pass = request.getParameter("uPass");
        PrintWriter out = response.getWriter();

        try {
            // Task 11: JDBC Connection
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/login_db", "root", "pari#1234");

            // Task 3: Prepared Statement - MUST use ? for parameters
            PreparedStatement ps = con.prepareStatement("SELECT * FROM students WHERE email=? AND password=?");
            
            // This maps 'email' to the first ? and 'pass' to the second ?
            ps.setString(1, email);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            // Task: Decision Making
            if (rs.next()) {
                // Task: Session Management
                HttpSession session = request.getSession();
                session.setAttribute("name", rs.getString("name")); // Store student name in session
                
                response.sendRedirect("welcome.jsp");
            } else {
                // Failure - Exception Handling / Error Feedback
                response.setContentType("text/html"); // Set content type so browser renders HTML
                out.println("<h3 style='color:red; text-align:center;'>Invalid Email or Password!</h3>");
                RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
                rd.include(request, response);
            }
            con.close(); // Good practice to close the connection
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}