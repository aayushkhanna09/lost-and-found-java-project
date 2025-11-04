<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Lost & Found</title>
</head>
<body>

    <c:if test="${sessionScope.user != null}">
        Welcome, ${sessionScope.user.name}! 
        <a href="logout">Logout</a>
    </c:if>
    <c:if test="${sessionScope.user == null}">
        <a href="login.jsp">Login</a>
        <a href="register.jsp">Register</a>
    </c:if>
    
    <hr>
    
    <h2>Report an Item</h2>
    <a href="report-lost.jsp">I Lost Something</a><br>
    <a href="report-found.jsp">I Found Something</a>
    
    <hr>
    
    <h2>Search Items</h2>
    <form action="search" method="GET">
        <input type="text" name="keyword">
        <input type="submit" value="Search">
    </form>
    
    <hr>

    <h2>All Items</h2>
    
    <c:forEach var="item" items="${items}">
        <div style="border: 1px solid black; margin: 10px; padding: 10px;">
            <h3>${item.title}</h3>
            <p><strong>Status: ${item.status}</strong></p>
            <p><strong>Description:</strong> ${item.description}</p>
            <p><strong>Location:</strong> ${item.location}</p>
            <p><strong>Date:</strong> ${item.dateLostFound}</p>
        </div>
    </c:forEach>

</body>
</html>