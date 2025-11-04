<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Register</title>
</head>
<body>
    <h2>Register</h2>
    <form action="register" method="POST">
        Student ID: <input type="text" name="studentId"><br/>
        Email: <input type="email" name="email"><br/>
        Full Name: <input type="text" name="name"><br/>
        Phone: <input type="text" name="phone"><br/>
        Password: <input type="password" name="password"><br/>
        <input type="submit" value="Register">
    </form>
    <br>
    <a href="login.jsp">Already have an account? Login</a>
</body>
</html>