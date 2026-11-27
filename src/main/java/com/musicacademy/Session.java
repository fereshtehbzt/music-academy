package com.musicacademy;

import java.time.LocalDate;

public class Session {
    private int id;
    private String courseName;
    private String teacherName;
    private LocalDate date;

    public Session(int id, String courseName, String teacherName) {
        this.id = id;
        this.courseName = courseName;
        this.teacherName = teacherName;
        this.date = LocalDate.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
