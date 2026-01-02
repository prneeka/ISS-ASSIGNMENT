package com.test.basics;

public class ExceptionTask {
    // "throws" is used in method signature
    public void validateAge(int age) throws ArithmeticException {
        if (age < 18) {
            
            throw new ArithmeticException("Not valid age"); 
        }
    }

    public static void main(String[] args) {
        ExceptionTask obj = new ExceptionTask();
        try {
            obj.validateAge(15);
        } catch (ArithmeticException e) { // Handling exception
            System.out.println("Caught Exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block always runs.");
        }
    }
}