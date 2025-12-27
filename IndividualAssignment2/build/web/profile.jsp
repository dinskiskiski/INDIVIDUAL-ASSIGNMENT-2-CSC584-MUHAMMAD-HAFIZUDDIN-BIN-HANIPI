<%@page import="com.profile.model.ProfileBean" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>
<head>
<title>Profile Created</title>
<link rel="stylesheet" href="CSS/style.css">
</head>
<body>
<div class="container profile-card">
<h1> Profile Created</h1>

        <jsp:useBean id="userProfile" class="com.profile.model.ProfileBean" scope="request" />
        
        <div class="profile-detail">
            <strong>Full Name:</strong><br>
            <jsp:getProperty name="userProfile" property="fullName" />
        </div>

        <div class="profile-detail">
            <strong>Student ID:</strong><br>
            <jsp:getProperty name="userProfile" property="studentID" />
        </div>

        <div class="profile-detail">
            <strong>Program:</strong><br>
            <jsp:getProperty name="userProfile" property="program" />
        </div>

        <div class="profile-detail">
            <strong>Email:</strong><br>
            <jsp:getProperty name="userProfile" property="email" />
        </div>

        <div class="profile-detail">
            <strong>Hobbies:</strong><br>
            <jsp:getProperty name="userProfile" property="hobbies" />
        </div>

        <div class="profile-detail">
            <strong>Self Introduction</strong><br>
            <jsp:getProperty name="userProfile" property="intro" />
        </div>

        <br>
        <div style="display: flex; gap: 10px; justify-content: center;">
            <a href="viewProfiles.jsp" style="text-decoration: none; color: #764ba2; font-weight: bold;">View All Profiles</a>
            <span>|</span>
            <a href="index.html" style="text-decoration: none; color: #666;">Create Another</a>
        </div>
    </div>
</body>


</html>