package com.example.demo.util.jdk21;

public class UnnamedPatternExample {
    public static void main(String[] args) {
    	
    	// you to ignore unused variables or parts of patterns
    	//Use _ for unused variables and patterns.
        Object obj = new int[]{1, 2, 3};

        if (obj instanceof int[] _) { // We don't need to use the array value
            System.out.println("It's an integer array");
        }

        record Point(int x, int y,String str) {}
        Point point = new Point(10, 20,"Herculas");

        // Ignore one component of the record pattern
        if (point instanceof Point(int x, int _,String _)) {
            System.out.println("X-coordinate is: " + x); // Only x is used
        }
    }
}
