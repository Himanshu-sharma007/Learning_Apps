package com.example.demo.util.snario.InterviewProgram;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StringProgram {
	public static void main(String[] args) {
	 // remove the the duplicate value
	//  each value count for every variable	
		String str =	"this project is completed by Himanshu and this project documentation is completed by Himanshu";
		String str1="hello";
		str1.toCharArray();
		
	 
	     List<String> result = Arrays.asList(str.split(" ")).stream().distinct().toList();
	     

			/*
			 * Map<char[], Long> result1 = Arrays.asList(str1.toCharArray()) .stream()
			 * .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
			 */
	        
	     
	     Map<Character, Long> result1  =     str.chars().
	     mapToObj(element -> (char) element)
	     .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
	     
	     result1.forEach((character, count) -> 
         System.out.println(character + " occurs " + count + " times"));
	                     
	     
	          //result1.forEach(str->{});

	}

}
