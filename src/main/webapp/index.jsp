<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Logging System 1</title>
</head>
<body>
    <h2>Enter A Log Message HERE : </h2>

<%
    if (request.getAttribute("error") != null) {
%>
    <p style="color:red;"><%= request.getAttribute("error") %></p>
<%
    }
%>


    <form action="log" method="post">
        <label for="message">Message ENTERED IS :</label><br>
        <textarea id="message" name="message" rows="4" cols="50" required></textarea><br><br>
        <button type="submit">Log Message HERE</button>
    </form>
</body>
</html>
