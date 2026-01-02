package com.test.basics;

public class XmlTask {
    public static void main(String[] args) {
        // Simulating a Student record in XML format
        String studentXml = "<?xml version=\"1.0\"?>\n" +
                            "<student>\n" +
                            "    <id>101</id>\n" +
                            "    <name>John Doe</name>\n" +
                            "    <college>Engineering College</college>\n" +
                            "</student>";

        System.out.println("--- TASK 10: XML DATA ---");
        System.out.println(studentXml);
    }
}