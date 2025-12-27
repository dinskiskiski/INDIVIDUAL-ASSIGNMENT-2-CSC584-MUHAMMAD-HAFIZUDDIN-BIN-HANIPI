package com.profile.model;

import java.io.Serializable;

public class ProfileBean implements Serializable 
{
    private String studentID;
    private String fullName;
    private String program;
    private String email;
    private String hobbies;
    private String intro;

    public ProfileBean() {}

    public String getStudentID() { return studentID; }
    public void setStudentID(String studentID) { this.studentID = studentID; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getProgram() { return program; }
    public void setProgram(String program) { this.program = program; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getHobbies() { return hobbies; }
    public void setHobbies(String hobbies) { this.hobbies = hobbies; }

    public String getIntro() { return intro; }
    public void setIntro(String intro) { this.intro = intro; }
}