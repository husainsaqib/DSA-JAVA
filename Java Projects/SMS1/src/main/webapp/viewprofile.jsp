
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="java.sql.*" %>
<%@ page import="com.db.DatabaseConfig" %>

<%
    if (session.getAttribute("user") == null) {
        response.sendRedirect("studentDAO.jsp");
        return;
    }

    String user = (String)session.getAttribute("user");

    DatabaseConfig db = new DatabaseConfig();
    Connection con = db.getConnection();

    String sql = "SELECT * FROM student WHERE sname=?";

    PreparedStatement ps = con.prepareStatement(sql);
    ps.setString(1, user);

    ResultSet rs = ps.executeQuery();

    if (rs.next()) {
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>View Profile</title>
</head>

<body>

    <h1 align="center">Campus360</h1>
    <h2 align="center">Student Profile</h2>

    <hr>

    <h3>Personal Information</h3>

   

    <p>Name: <%= rs.getString("sname") %></p>

    

    <p>Email: <%= rs.getString("email") %></p> -->

    <br>

    <a href="studentdashboard.jsp">Back to Dashboard</a>

    <br><br>

    <a href="updateProfile.jsp">Update Profile</a>

    <br><br>

    <a href="Logout">Logout</a>

</body>
</html>

<%
    } else {
        out.println("Student profile not found.");
    }

    if (rs != null) rs.close();
    if (ps != null) ps.close();
    if (con != null) con.close();
%>
