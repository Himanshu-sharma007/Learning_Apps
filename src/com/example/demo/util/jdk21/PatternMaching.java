package com.example.demo.util.jdk21;

public class PatternMaching {

    // Method to handle different object types using switch pattern matching
    public static <T> void handleObject(T obj) {
        switch (obj) {
            case Integer i -> printDetails(i);       // Calls generic method with Integer
            case String s -> printDetails(s);        // Calls generic method with String
            case Double d -> printDetails(d);        // Calls generic method with Double
            default -> System.out.println("Unknown type");
        }
    }

    // Generic method to print details of any object
    public static <T> void printDetails(T item) {
        System.out.println("Value: " + item + ", Type: " + item.getClass().getSimpleName());
    }

    public static void main(String[] args) {
        // Testing the switch statement with different object types
        handleObject(42);            // Integer
        handleObject("Hello");       // String
        handleObject(3.14);          // Double
        handleObject(true);   
        // Unknown type (boolean)
    }
}
