package com.example.demo.util.jdk21;
import java.util.*;

public class SequencedCollectionExample {
    public static void main(String[] args) {
        // Creating a sequenced collection (List)
        List<String> names = List.of("Alice", "Bob", "Charlie");

        // Accessing first and last elements using sequenced methods
        System.out.println("First element: " + names.get(0)); // First element
        System.out.println("Last element: " + names.get(names.size() - 1)); // Last element

        // Reverse iteration using sequenced collection
        for (String name : names.stream().sorted(Comparator.reverseOrder()).toList()) {
            System.out.println("Reversed: " + name);
        }
    }
}
