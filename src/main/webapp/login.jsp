<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login</title>
</head>
<body>
    <h2>Login</h2>
    
    <p style="color:red;">${requestScope.error}</p>

    <form action="login" method="POST">
        Email: <input type="text" name="email"><br/>
        Password: <input type="password" name="password"><br/>
        <input type="submit" value="Login">
    </form>
    <br>
    <a href="register.jsp">Don't have an account? Register</a>
</body>
</html>