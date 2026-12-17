<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Registration Successful</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<div class="page">
    <h1>Registration Successful</h1>
    <div class="box">
        <table>
            <tr><th>Roll No</th><td><c:out value="${rollNo}"/></td></tr>
            <tr><th>Name</th><td><c:out value="${name}"/></td></tr>
            <tr><th>Course</th><td><c:out value="${course}"/></td></tr>
            <tr><th>Semester</th><td><c:out value="${semester}"/></td></tr>
            <tr><th>City</th><td><c:out value="${city}"/></td></tr>
        </table>
    </div>
    <a class="button" href="register.jsp">Register another student</a>
</div>
</body>
</html>
