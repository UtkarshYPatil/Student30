<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Registration</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<div class="page">
    <h1>Student Registration</h1>
    <c:if test="${not empty error}">
        <p class="error"><c:out value="${error}"/></p>
    </c:if>
    <form class="box" action="register" method="post">
        <label>Roll No <input type="text" name="rollNo" value="<c:out value='${rollNo}'/>"></label>
        <label>Name <input type="text" name="name" value="<c:out value='${name}'/>"></label>
        <label>Course
            <select name="course">
                <option value="">-- Select --</option>
                <option ${course == 'BCA' ? 'selected' : ''}>BCA</option>
                <option ${course == 'BSc CS' ? 'selected' : ''}>BSc CS</option>
                <option ${course == 'BTech' ? 'selected' : ''}>BTech</option>
                <option ${course == 'MCA' ? 'selected' : ''}>MCA</option>
            </select>
        </label>
        <label>Semester <input type="number" name="semester" min="1" max="8" value="<c:out value='${semester}'/>"></label>
        <label>City <input type="text" name="city" value="<c:out value='${city}'/>"></label>
        <button type="submit">Register</button>
    </form>
</div>
</body>
</html>
