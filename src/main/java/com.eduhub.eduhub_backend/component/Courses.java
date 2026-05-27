package com.eduhub.eduhub_backend.component;

import org.springframework.stereotype.Component;

@Component
public class Courses {
    private int courseCode;
    private String subjectName;
    private int credits;

    public Courses() {
    }

    public Courses(int courseCode, String subjectName, int credits){
        this.courseCode=courseCode;
        this.subjectName=subjectName;
        this.credits=credits;
    }

    public int getCourseCode() {
        return courseCode;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public int getCredits() {
        return credits;
    }

    public void setCourseCode(int courseCode) {
        this.courseCode = courseCode;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }
}
