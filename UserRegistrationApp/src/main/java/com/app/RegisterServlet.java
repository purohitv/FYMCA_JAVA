package com.app;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

// Tomcat 10/11 uses jakarta. If using Tomcat 9, change 'jakarta' to 'javax'
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // MySQL Database credentials
    private static final String DB_URL = "jdbc:mysql://localhost:3306/testdb";
    private static final String DB_USER = "root";
    private static final String DB_PWD = "root"; // Ensure this is your actual Ubuntu MySQL password

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // 1. Get the data submitted from the JSP form
        String fullName = request.getParameter("fullname");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String country = request.getParameter("country");

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            // 2. Load the MySQL Driver manually for the web environment
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 3. Connect to the database
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);

            // 4. Create the SQL INSERT query
            // We use '?' placeholders to prevent SQL Injection hacking
            String sql = "INSERT INTO users (fullname, email, password, country) VALUES (?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, fullName);
            pstmt.setString(2, email);
            pstmt.setString(3, password);
            pstmt.setString(4, country);

            // 5. Execute the query
            int rowsAffected = pstmt.executeUpdate();

            // 6. Output success or failure back to the web browser
            out.println("<html><body style='font-family: Arial; text-align: center; margin-top: 50px;'>");
            if (rowsAffected > 0) {
                out.println("<h2 style='color: green;'>Registration Successful!</h2>");
                out.println("<p>Welcome, " + fullName + "!</p>");
            } else {
                out.println("<h2 style='color: red;'>Registration Failed!</h2>");
            }
            out.println("<br><a href='register.jsp'>Go Back</a>");
            out.println("</body></html>");

        } catch (ClassNotFoundException e) {
            out.println("<h3 style='color:red;'>Error: MySQL Driver not found in WEB-INF/lib!</h3>");
            e.printStackTrace();
        } catch (SQLException e) {
            out.println("<h3 style='color:red;'>Database Error: " + e.getMessage() + "</h3>");
            e.printStackTrace();
        } finally {
            // 7. Always close database connections to prevent memory leaks
            try {
                if (pstmt != null) pstmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}