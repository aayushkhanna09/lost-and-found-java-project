<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Report Lost Item</title>
</head>
<body>
    <h2>Report a Lost Item</h2>
    
    <form action="items" method="POST">
        <input type="hidden" name="status" value="LOST">
        
        Title: <input type="text" name="title"><br/>
        Description: <textarea name="description"></textarea><br/>
        Location Lost: <input type="text" name="location"><br/>
        Date Lost: <input type="date" name="dateLostFound"><br/>
        
        Category: 
        <select name="categoryId">
            <option value="1">Electronics</option>
            <option value="2">Books</option>
            <option value="3">Keys</option>
            <option value="4">Other</option>
        </select><br/>
        
        <input type="submit" value="Report Lost Item">
    </form>
    <br>
    <a href="items">Back to main list</a>
</body>
</html>