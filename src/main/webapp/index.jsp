<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css" type="text/css">
</head>
<body>
    <h1>Music Store</h1>

    <p>
        <a href="${pageContext.request.contextPath}/download">Download Music</a><br>
        <a href="${pageContext.request.contextPath}/loadProducts">CD List &amp; Cart</a><br>
        <a href="${pageContext.request.contextPath}/emailList">Email List &amp; Survey</a>
    </p>
</body>
</html>
