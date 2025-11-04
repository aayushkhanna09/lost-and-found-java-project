<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Search Results</title>
</head>
<body>
    <a href="items">Back to Main List</a>
    <hr>

    <h2>Search Results for "${keyword}"</h2>
    
    <c:forEach var="item" items="${items}">
        <div style="border: 1px solid black; margin: 10px; padding: 10px;">
            <h3>${item.title}</h3>
            <p><strong>Status: ${item.status}</strong></p>
            <p><strong>Description:</strong> ${item.description}</p>
            <p><strong>Location:</strong> ${item.location}</p>
            <p><strong>Date:</strong> ${item.dateLostFound}</p>
        </div>
    </c:forEach>
    
    <c:if test="${empty items}">
        <p>No items found matching your search.</p>
    </c:if>

</body>
</html>