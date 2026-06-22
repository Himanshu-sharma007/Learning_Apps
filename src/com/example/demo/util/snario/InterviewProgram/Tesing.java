package com.example.demo.util.snario.InterviewProgram;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Tesing {
public static void main(String[] args) {
	String str ="Herculas";
	String reversed = IntStream.range(0, str.length())  // Range from 0 to length of the string
            .mapToObj(i -> str.charAt(str.length() - 1 - i))  // Get characters in reverse order
            .map(String::valueOf)  // Convert character to String
            .collect(Collectors.joining());  // Join the characters to form the reversed string

        System.out.println("Reversed string: " + reversed); 
}
}
