<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Log Saved</title>
</head>
<body>
    <h2>Log Saved Successfully</h2>
    <p>Logged message:</p>
    <blockquote>
        <pre><%= request.getAttribute("loggedMessage") %></pre>
    </blockquote>
    <p><a href="index.jsp">Back</a></p>
</body>
</html>
