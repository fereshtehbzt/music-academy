package com.musicacademy;

import java.time.LocalDate;

public class Session {
    private int id;
    private String courseName;
    private String teacherName;
    private LocalDate date;
    private int roomNumber;

    public Session(int id, String courseName, String teacherName, int roomNumber) {
        this.id = id;
        this.courseName = courseName;
        this.teacherName = teacherName;
        this.date = LocalDate.now();
        this.roomNumber = roomNumber;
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

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }
}
