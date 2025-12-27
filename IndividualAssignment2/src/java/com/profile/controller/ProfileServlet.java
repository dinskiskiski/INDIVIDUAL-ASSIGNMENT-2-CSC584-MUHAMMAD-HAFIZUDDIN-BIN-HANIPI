package com.profile.controller;

import com.profile.model.ProfileBean;
import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ProfileServlet extends HttpServlet 
{
    
    private final String DB_URL = "jdbc:derby://localhost:1527/student_profiles";
    private final String DB_USER = "app";
    private final String DB_PASS = "app";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException 
    {
        
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if (action == null) action = "create";

        ProfileBean profile = new ProfileBean();
        profile.setStudentID(request.getParameter("studentID"));
        profile.setFullName(request.getParameter("fullName"));
        profile.setProgram(request.getParameter("program"));
        profile.setEmail(request.getParameter("email"));
        profile.setHobbies(request.getParameter("hobbies"));
        profile.setIntro(request.getParameter("intro"));

        try 
        {
            Class.forName("org.apache.derby.jdbc.ClientDriver");
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) 
            {
                PreparedStatement ps;

                if ("delete".equalsIgnoreCase(action)) 
                {
                    ps = conn.prepareStatement("DELETE FROM profile WHERE studentID = ?");
                    ps.setString(1, profile.getStudentID());
                } 
                else if ("update".equalsIgnoreCase(action)) 
                {
                    ps = conn.prepareStatement("UPDATE profile SET fullName=?, program=?, email=?, hobbies=?, intro=? WHERE studentID=?");
                    ps.setString(1, profile.getFullName());
                    ps.setString(2, profile.getProgram());
                    ps.setString(3, profile.getEmail());
                    ps.setString(4, profile.getHobbies());
                    ps.setString(5, profile.getIntro());
                    ps.setString(6, profile.getStudentID());
                } 
                else 
                {
                    ps = conn.prepareStatement("INSERT INTO profile (studentID, fullName, program, email, hobbies, intro) VALUES (?, ?, ?, ?, ?, ?)");
                    ps.setString(1, profile.getStudentID());
                    ps.setString(2, profile.getFullName());
                    ps.setString(3, profile.getProgram());
                    ps.setString(4, profile.getEmail());
                    ps.setString(5, profile.getHobbies());
                    ps.setString(6, profile.getIntro());
                }
                ps.executeUpdate();
            }

            if ("delete".equalsIgnoreCase(action)) 
            {
                response.sendRedirect("viewProfiles.jsp");
            } 
            else 
            {
                request.setAttribute("userProfile", profile);
                request.getRequestDispatcher("profile.jsp").forward(request, response);
            }
        } 
        catch (Exception e) 
        {
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}