package com.student.bean;

/**
 * Student.java
 * This is a model class represents a Student entity
 */
public class Student {
    private int id;
    private String rollNo;
    private String name;
    private String course;
    private String email;
    private String contact;

    // Default constructor
    public Student() {}

    // Constructor with all fields
    public Student(String rollNo, String name, String course, String email, String contact) {
        super();
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.email = email;
        this.contact = contact;
    }
    
    // Constructor with id
    public Student(int id, String rollNo, String name, String course, String email, String contact) {
        super();
        this.id = id;
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.email = email;
        this.contact = contact;
    }


    // Getters and Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getRollNo() {
        return rollNo;
    }
    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getContact() {
        return contact;
    }
    public void setContact(String contact) {
        this.contact = contact;
    }
}
