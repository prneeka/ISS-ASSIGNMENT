package com.test.basics;

public class JsonTask {
    public static void main(String[] args) {
        // Simulating a Student object converted to JSON format
        String studentJson = "{\n" +
                             "  \"id\": 101,\n" +
                             "  \"name\": \"John Doe\",\n" +
                             "  \"skills\": [\"Java\", \"SQL\", \"Servlets\"]\n" +
                             "}";
        
        System.out.println("--- TASK 9: JSON DATA ---");
        System.out.println(studentJson);
    }
}