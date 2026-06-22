package com.example.demo.util.snario.InterviewProgram;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseString {
public static void main(String[] args) {
	String str="hello";
	
	 // Reverse the string using Stream API
    String reversed = IntStream.range(0, str.length()) // Generate indices 0 to str.length() - 1
                               .mapToObj(i -> String.valueOf(str.charAt(str.length() - 1 - i))) // Reverse index
                               .collect(Collectors.joining()); // Join characters into a string

    System.out.println("Original: " + str);
    System.out.println("Reversed: " + reversed);

}
}
