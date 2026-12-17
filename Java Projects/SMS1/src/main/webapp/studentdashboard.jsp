<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ include file="header.html" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%
    if (session.getAttribute("user") == null) {
        response.sendRedirect("studentDAO.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Dashboard</title>
</head>
<body>


    <hr>

    <h3>
        Welcome, ${sessionScope.user}!
    </h3>

    <h3>Student Menu</h3>

    <ul>
        <li><
            <a href="viewprofile.jsp">View My Profile</a>>
        </li>

        <li>
            <a href="updateProfile.jsp">Update My Details</a>
        </li>

        <li>
            <a href="Logout.jsp"></a>
        </li>
    </ul>

</body>
</html>

</body>
</html>