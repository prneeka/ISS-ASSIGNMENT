package com.test.basics;
import java.io.*; // Required for File operations

public class FileTask {
    public static void main(String[] args) {
        String fileName = "AssignmentTest.txt";

        System.out.println("--- TASK 12: FILE READ/WRITE ---");
        
        // 1. Writing to a file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write("This is data stored for Task 12.\n");
            writer.write("Java File I/O is successful!");
            System.out.println("Data written to " + fileName);
        } catch (IOException e) {
            System.out.println("An error occurred during writing.");
            e.printStackTrace();
        }

        // 2. Reading from the file
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            System.out.println("Reading content from file:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("An error occurred during reading.");
            e.printStackTrace();
        }
    }
}