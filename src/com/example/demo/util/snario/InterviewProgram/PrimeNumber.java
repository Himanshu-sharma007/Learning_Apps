package com.example.demo.util.snario.InterviewProgram;

import java.util.List;


public class PrimeNumber {
    public static void main(String[] args) {
        List<Integer> intList = List.of(1, 2, 3, 4, 4, 5, 6, 8,9);

       
        List<Integer> primes = intList.stream()
                                      .filter(PrimeNumber::isPrime).toList();
                            

        System.out.println(primes);
        System.out.println(Math.sqrt(5));
    }
   private static boolean isPrime(int element) {
	   if(element<=1) 
		   return false;
	   
	   for(int i=2; i<=Math.sqrt(element); i++) {
		   
		   
		   if(element % i== 0) {
			   
			   return false;
		   }
		   
	   }
	  
	   return true;
   }
}
