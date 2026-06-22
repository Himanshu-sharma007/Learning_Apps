import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class InterviewProgram {
	public static void main(String[] args) {
		// write program of even number and odd number
		
		  List<Integer>  intList =  List.of(1,3,4,5,6,5,9,83);
		  String str ="HimanshuSharma";
		  str.chars().mapToObj(c -> (char) c)
		  .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
		  .entrySet().stream().forEach(element-> 
		    {
		    	System.out.println("value===>>" + element.getKey() + " " + element.getValue());
		    	
		    });
		  
		  intList.stream().max(Comparator.naturalOrder()).get();
		  intList.stream().min(Comparator.naturalOrder()).get();
		  
		  //Short the list In Reverse Order
		  intList.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
		  
		  //Merge Two unsorted Arrays into single shorted Arrays without duplicate
		  int arr[] =  {1,2,3,4,5};
		  int arr1[] = {1,2,3,4,5};
		  int[] twoMerge = IntStream.concat(Arrays.stream(arr), Arrays.stream(arr1)).sorted().toArray();
		
		   System.out.println("Two Merge Arrays {} " + twoMerge);
		   
		   // three max and min number from the list
		   // three max number 
		   intList.stream().sorted().limit(3).forEach(System.out::println);
		   // three min number
		   intList.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);
		  
		   //short list of string increasing order of Their Length 
			    List<String> str1 = 
			    		List.of("Hi","Am","Himanshu","Sharma"); 
			    str1.stream().sorted(Comparator.comparing(String::length).reversed()).forEach(System.out::println);
			    
		  // Sum of Average of all the Elements of an Arrays 
			    //Sum
			     Arrays.stream(arr).sum();
			    //Average
			    Arrays.stream(arr).average().getAsDouble();
			   
		  // Reverse an Integer Arrays
			    
			    IntStream.rangeClosed(1, arr.length)
			                               .map(i-> arr[arr.length-i]).toArray();	  
		         str1
		         .stream()
		         .skip(str1.size()-1)
		         .findFirst()
		         .ifPresent(result-> System.out.print(result));
		  
		  
		  
		  
	}

}
