package com.example.demo.util.snario.InterviewProgram;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CommonProgram {
	public static void main(String[] args) {
		
		 System.out.println("===>>" + IntStream.range(1,10).sum());
		 Set<Integer> set = new HashSet<>();
		 Map<Integer, Long> result = List.of(1,2,3,4,5,5,5,5,6,6,6,6,77,77,77).stream().filter(element-> !set.add(element)).
		 collect(Collectors.groupingBy(k-> k, Collectors.counting()));
		 System.out.println(result);
		 
		          // even or odd
         
		 List<Integer> intlist  = List.of(1,2,3,4,5,6,7,8,7,7,7,9,9); 
		         Map<Boolean, List<Integer>> result1 = intlist.stream().collect(Collectors.partitioningBy(element-> element % 2 ==0));
		         System.out.println("====>>" + result1.get(true).stream().map(e-> e*e).toList());
		         
		         // Reverse Program
		         
		         String str ="Hello";
		         
		     List<String> reverseString =     IntStream.range(0, str.length())
		                                       .mapToObj(i -> str.length()-1-i)
		                                       .map(String::valueOf).toList();
		     
		    System.out.println("reverseString" + reverseString);
		         
		         
		         
		         
		         
		 
		
	
	
	}

}
