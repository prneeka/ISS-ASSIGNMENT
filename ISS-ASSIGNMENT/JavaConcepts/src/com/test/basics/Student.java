package com.test.basics;

public class Student {
    // State (Instance Variables / Basic Datatypes)
    private int id; 
    private String name;
    private final String college = "Engineering College"; // Final keyword

    // Constructor (Task 1)
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Encapsulation (Getters and Setters)
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    // Behavior (Method)
    public void displayDetails() {
        System.out.println("ID: " + id + ", Name: " + name + ", College: " + college);
    }
}


