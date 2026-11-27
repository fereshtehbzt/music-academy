package com.musicacademy;

public class Course {
    private int id;
    private String title;
    private int duration;
    private int capacity;
    private  double price;

    public Course(int id, String title, int duration, int capacity, double price) {
        this.id = id;
        this.title = title;
        this.duration = duration;
        this.capacity = capacity;
         this.price = price;
    }

    public boolean hasCapacity() {
        if (capacity > 0) {
            return true;
        } else {
            return false;
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
