package com.test.basics;

import java.util.*;

public class MainApp {
    public static void main(String[] args) {
        
        System.out.println("--- TASK 1: BASICS OF JAVA ---");
        // Creating an Object (Task 1)
        JavaBasics student1 = new JavaBasics(101, "John Doe");
        student1.displayInfo(); // Calling a Method
        student1.checkAttendance(25); // Decision Making & Loops
        System.out.println();

        System.out.println("--- TASK 6: EXCEPTION HANDLING ---");
        ExceptionTask exceptionDemo = new ExceptionTask();
        try {
            // This will trigger the 'throw' keyword logic inside the method
            exceptionDemo.validateAge(15); 
        } catch (ArithmeticException e) {
            System.out.println("Caught Expected Exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block: This always runs after try/catch.");
        }
        System.out.println();

        System.out.println("--- TASK 7: COLLECTIONS ---");
        // Note: We are using the main logic provided in the CollectionTask earlier
        List<String> names = new ArrayList<>();
        names.add("Zara");
        names.add("Alice");
        names.add("Bob");
        
        System.out.println("Original List: " + names);
        Collections.sort(names); // Task 7.1: Sorting
        System.out.println("Sorted List (Comparator/Comparable logic): " + names);
        System.out.println();

        System.out.println("--- TASK 8: MULTITHREADING ---");
        try {
            // Running the thread logic
            SharedResource resource = new SharedResource();
            Thread t1 = new Thread(() -> {
                for(int i=0; i<500; i++) resource.increment();
            });
            t1.start();
            t1.join(); // Waiting for thread to finish
            System.out.println("Thread-safe Count (using synchronized): " + resource.getCount());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
     
        JsonTask.main(null);
        System.out.println();
        
        XmlTask.main(null);
        System.out.println();
        
        JdbcTask.main(null);
        
        FileTask.main(null);
    }
}