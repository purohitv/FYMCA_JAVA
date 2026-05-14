package com.demo;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// The @WebServlet annotation maps this servlet to the URL we used in the HTML form's 'action' attribute
@WebServlet("/DemoServlet")
public class DemoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // ---------------------------------------------------------
    // This method automatically runs when a form uses method="GET"
    // ---------------------------------------------------------
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Set response type to HTML
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Retrieve data sent from the HTML form
        String name = request.getParameter("userName");

        // Send back a web page
        out.println("<html><body>");
        out.println("<h2 style='color: blue;'>GET Request Processed Successfully!</h2>");
        out.println("<p>Hello, <strong>" + name + "</strong></p>");
        out.println("<p><em>Notice how your name is visible in the browser's URL bar at the top! This is how GET works.</em></p>");
        out.println("<a href='index.html'>Go Back</a>");
        out.println("</body></html>");
    }

    // ---------------------------------------------------------
    // This method automatically runs when a form uses method="POST"
    // ---------------------------------------------------------
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Set response type to HTML
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Retrieve data sent from the HTML form
        String email = request.getParameter("userEmail");

        // Send back a web page
        out.println("<html><body>");
        out.println("<h2 style='color: green;'>POST Request Processed Successfully!</h2>");
        out.println("<p>Email registered: <strong>" + email + "</strong></p>");
        out.println("<p><em>Notice how your email is NOT visible in the browser's URL bar. POST sends data secretly in the request body.</em></p>");
        out.println("<a href='index.html'>Go Back</a>");
        out.println("</body></html>");
    }
}