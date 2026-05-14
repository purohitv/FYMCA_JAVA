<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>User Registration</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f4f4; padding: 50px; }
        .container { background: white; padding: 30px; border-radius: 8px; width: 350px; margin: auto; box-shadow: 0px 0px 10px #ccc; }
        input[type="text"], input[type="email"], input[type="password"], select { width: 100%; padding: 10px; margin: 10px 0px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box;}
        input[type="submit"] { width: 100%; background-color: #28a745; color: white; padding: 10px; border: none; border-radius: 4px; cursor: pointer; font-size: 16px;}
        input[type="submit"]:hover { background-color: #218838; }
    </style>
</head>
<body>

<div class="container">
    <h2 style="text-align: center;">Sign Up</h2>
    
    <!-- The form sends data to 'RegisterServlet' using the hidden POST method -->
    <form action="RegisterServlet" method="POST">
        <label>Full Name:</label>
        <input type="text" name="fullname" required>
        
        <label>Email Address:</label>
        <input type="email" name="email" required>
        
        <label>Password:</label>
        <input type="password" name="password" required>
        
        <label>Country:</label>
        <select name="country">
            <option value="India">India</option>
            <option value="USA">USA</option>
            <option value="UK">UK</option>
            <option value="Canada">Canada</option>
            <option value="Other">Other</option>
        </select>
        
        <input type="submit" value="Register Now">
    </form>
</div>

</body>
</html>