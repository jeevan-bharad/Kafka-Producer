package com.jj.kafka.model;

public class Course {
    private String courseId;
    private String title;
    private String training;
    private double price;

    public Course(String courseId, String title, String training, double price) {
        this.courseId = courseId;
        this.title = title;
        this.training = training;
        this.price = price;
    }

    public Course() {
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTraining() {
        return training;
    }

    public void setTraining(String training) {
        this.training = training;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", title='" + title + '\'' +
                ", training='" + training + '\'' +
                ", price=" + price +
                '}';
    }
}
