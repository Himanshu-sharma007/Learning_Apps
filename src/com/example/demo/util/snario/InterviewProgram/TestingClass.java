package com.example.demo.util.snario.InterviewProgram;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class TestingClass {
	public static void main(String[] args) {
	List<Day> days = new ArrayList<>();

	        // Adding data to the list
	        days.add(new Day(1, "1st June", 20));
	        days.add(new Day(2, "2nd June", 30));
	        days.add(new Day(3, "3rd June", 50));
	        days.add(new Day(4, "4th June", 40));
	        days.add(new Day(5, "5th June", 30));
	        days.add(new Day(6, "6th June", 20));

	        // get the first highest temprature 
	        //map<Integer,List<Day>>
	            
			/*
			 * Optional<Day> result =
			 * days.stream().collect(Collectors.maxBy(Comparator.comparing(Day::
			 * getTemperature))); System.out.println("first highest ==>>" + result);
			 * 
			 * Optional<Day> result1 =
			 * days.stream().max(Comparator.comparingDouble(Day::getTemperature));
			 * System.out.println("first result===>" + result1);
			 */
	   
	  days.stream()
			                 .collect(Collectors.groupingBy(Day::getTemperature))
	    .entrySet()
	     .stream()
	     .sorted(Map.Entry.comparingByKey(Comparator.reverseOrder()))
	     .limit(1).findAny().ifPresent(entry -> {
         System.out.println("Second highest temperature: " + entry.getKey());
         System.out.println("Days: " + entry.getValue());
     });
	     
	  
	  
   
	   
	   
	             
		/*
		 * Optional<Entry<Integer, List<Day>>> result2 = days.stream()
		 * .collect(Collectors.groupingBy(Day::getTemperature ))
		 * .entrySet().stream().sorted((o1, o2) -> o2.getKey()-o1.getKey())
		 * .skip(1).findFirst();
		 * 
		 * Map<Object, Object> result3 = result2.entrySet().stream()
		 * .sorted(Map.Entry.comparingByKey(Comparator.reverseOrder())) .limit(2)
		 * .collect(Collectors.toMap(Map.Entry::getKey, t -> t.getValue()));
		 * 
		 * 
		 * System.out.println("result===>>" + result2.get());
		 */
	        
	             
	        
	}

}
