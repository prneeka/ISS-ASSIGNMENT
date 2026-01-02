package com.test.basics;

public class JavaBasics {
    // 1. State (Instance variables) & Datatypes
    private int studentId; 
    public String studentName; 
    
    // 2. Final keyword (Constant value)
    public final String COLLEGE_NAME = "Engineering College"; 

    // 3. Constructor
    public JavaBasics(int id, String name) {
        this.studentId = id;
        this.studentName = name;
    }

    // 4. Method (Behavior)
    public void displayInfo() {
        System.out.println("ID: " + studentId + " Name: " + studentName + " College: " + COLLEGE_NAME);
    }

    // 5. Decision Making & Loop Control
    public void checkAttendance(int days) {
        if (days > 20) { // Decision making
            System.out.println("Attendance is good.");
        }
        
        System.out.print("Counting days: ");
        for (int i = 1; i <= 3; i++) { // Loop control
            System.out.print(i + " ");
        }
        System.out.println();
    }
}