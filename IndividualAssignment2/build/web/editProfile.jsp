<%@page import="java.sql.*" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>
<head>
<title>Edit Student Profile</title>
<link rel="stylesheet" href="CSS/style.css">
</head>
<body>
<div class="container">
<h1>Update Profile</h1>
<%
String id = request.getParameter("id");
try {
Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/student_profiles", "app", "app");
PreparedStatement ps = conn.prepareStatement("SELECT * FROM profile WHERE studentID=?");
ps.setString(1, id);
ResultSet rs = ps.executeQuery();
if(rs.next()) {
%>
<form action="ProfileServlet" method="post">
<input type="hidden" name="action" value="update">
<input type="hidden" name="studentID" value="<%= rs.getString("studentID") %>">

            <div class="form-group">
                <label>Full Name:</label>
                <input type="text" name="fullName" value="<%= rs.getString("fullName") %>" required>
            </div>
            <div class="form-group">
                <label>Program:</label>
                <input type="text" name="program" value="<%= rs.getString("program") %>" required>
            </div>
            <div class="form-group">
                <label>Email:</label>
                <input type="email" name="email" value="<%= rs.getString("email") %>" required>
            </div>
            <div class="form-group">
                <label>Hobbies:</label>
                <input type="text" name="hobbies" value="<%= rs.getString("hobbies") %>">
            </div>
            <div class="form-group">
                <label>Self Introduction</label>
                <textarea name="intro" rows="3"><%= rs.getString("intro") %></textarea>
            </div>
            <input type="submit" value="Update Profile Information">
        </form>
        <%
                }
                conn.close();
            } catch(Exception e) { out.println(e.getMessage()); }
        %>
        <br>
        <a href="viewProfiles.jsp" style="color: #764ba2; font-size: 0.9em;">Cancel and Return</a>
    </div>
</body>


</html>