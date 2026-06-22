package com.example.demo.util.snario.InterviewProgram;
import java.util.List;

public class InterviewProgram {
    public static void main(String[] args) {
        List<Integer> intList = List.of(1, 2, 3, 4, 5);
        
        // Process each element to determine if even or calculate the square if odd
        List<Integer> resultList = intList.stream()
                                          .map(InterviewProgram::isEvenOrOdd)
                                          .flatMap(List::stream)
                                          .toList();
                             
        
        System.out.println("Result: " + resultList);
        
        List<Integer> resultList1 = intList.stream()
                .map(element -> element % 2 == 0 ? element : element * element)
                .toList();
           System.out.println("Result: " + resultList1);
           
           
    }
    
    
    
    public static List<Integer> isEvenOrOdd(int element) {
        if (element % 2 == 0) {
            System.out.println("Even Number: " + element);
            return List.of(element); // Return the even number
        } else {
            int square = element * element;
            System.out.println("Square of Odd Number: " + square);
            return List.of(square); // Return the square of the odd number
        }
    }
    
    
}
