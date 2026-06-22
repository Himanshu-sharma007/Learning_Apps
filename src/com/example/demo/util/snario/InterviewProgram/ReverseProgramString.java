package com.example.demo.util.snario.InterviewProgram;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseProgramString {
	public static void main(String[] args) {
		 String str="Herculas"; 
		
		/*
		 * String str="Herculas"; char [] arr = str.toCharArray(); String[] rev = new
		 * String[str.length()];
		 * 
		 * for (int i = 0; i < arr.length; i++) { if(i==0) { rev[str.length()-1] =
		 * String.valueOf(arr[i]); } rev[str.length()-1-i] = String.valueOf(arr[i]); }
		 * 
		 * for (String string : rev) { System.out.println(string);
		 * 
		 * }
		 */
	 
	 
	 // writing same program with Stream Api
	 
	List<String> result = str.chars()
	.mapToObj(i -> str.charAt(str.length()-2-i))
	.map(String::valueOf)
	.toList();
	
	
	String reversed = str.chars()
            .mapToObj(i -> String.valueOf(str.charAt(str.length() - 1 - i)))
            .collect(Collectors.joining());

System.out.println(reversed);


	 
	    
	    
	    
	}

}
