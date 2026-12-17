
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>getAllStudents</title>
</head>
<body>
    <h1>getAllStudents</h1>
    <%=request.getAttribute("getAllStudents")%>
    <%=request.getAttribute("gender")%>
    <%=request.getAttribute("enrolled")%>
    <%=request.getAttribute("sort")%>
</body>
</html>
