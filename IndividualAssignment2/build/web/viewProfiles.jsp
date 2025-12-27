<%@page import="java.sql.*" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>
<head>
<title>All Student Profiles</title>
<link rel="stylesheet" href="CSS/style.css">
<style>
.container { width: 1200px; max-width: 98%; max-height: 95vh; overflow-y: auto; padding: 20px; }
table { width: 100%; border-collapse: collapse; margin-top: 20px; background: white; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
th { background: #764ba2; color: white; padding: 12px; font-size: 0.85em; text-transform: uppercase; }
td { padding: 10px; border-bottom: 1px solid #eee; text-align: left; font-size: 0.8em; vertical-align: top; }
.intro-cell { max-width: 200px; font-style: italic; color: #666; }
.action-links a { color: #764ba2; text-decoration: none; font-weight: bold; }
.delete-btn { color: #ff4d4d; background: none; border: none; font-weight: bold; cursor: pointer; padding: 0; font-family: inherit; }
</style>
</head>
<body>
<div class="container">
<h1>Student Profiles</h1>
<table>
<tr>
<th>Student ID</th>
<th>Full Name</th>
<th>Program</th>
<th>Email</th>
<th>Hobbies</th>
<th>Self Introduction</th>
<th>Actions</th>
</tr>
<%
try {
Class.forName("org.apache.derby.jdbc.ClientDriver");
Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/student_profiles", "app", "app");
Statement stmt = conn.createStatement();
ResultSet rs = stmt.executeQuery("SELECT * FROM profile");
while(rs.next()) {
%>
<tr>
<td><%= rs.getString("studentID") %></td>
<td><%= rs.getString("fullName") %></td>
<td><%= rs.getString("program") %></td>
<td><%= rs.getString("email") %></td>
<td><%= rs.getString("hobbies") %></td>
<td class="intro-cell"><%= rs.getString("intro") %></td>
<td class="action-links">
<a href="editProfile.jsp?id=<%= rs.getString("studentID") %>">Update</a> |
<form action="ProfileServlet" method="post" style="display:inline;" onsubmit="return confirm('Delete this student record?');">
<input type="hidden" name="action" value="delete">
<input type="hidden" name="studentID" value="<%= rs.getString("studentID") %>">
<button type="submit" class="delete-btn">Delete</button>
</form>
</td>
</tr>
<%
}
conn.close();
} catch(Exception e) { out.println("<tr><td colspan='7'>Error: " + e.getMessage() + "</td></tr>"); }
%>
</table>

<a href="index.html" style="color: #764ba2; font-weight: bold;">+ Create New Profile</a>
</div>
</body>
</html>