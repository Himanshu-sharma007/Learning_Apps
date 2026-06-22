package com.example.demo.util.snario.InterviewProgram;


import java.util.List;

public class PairProgram {
	
	public static void main(String[] args) {
    List<Integer> intList =	 List.of(1,3,4,5,6,2,3);
 
      for (int i = 0; i < args.length; i++) {
		for (int j = 0; j < args.length; j++) {
			
			if( i+j ==5 ) {
				
				System.out.println("parr====>>" + i + j);
			}
		}
	}
      
      
      intList.stream()
                 .flatMap(i-> intList.stream()
                 .filter(j-> i <j && i+j ==5).map(j -> "(" + i + ", " + j + ")"))
                 .toList();
 
	}

}
