package com.javainterview.emp;
import java.util.List;
import java.util.stream.Collectors;

public class PairPrgram {
    public static void main(String[] args) {
        List<Integer> intList = List.of(1, 2, 3, 4);

        // Find pairs that sum up to 5
        List<String> pairs = intList.stream()
            .flatMap(i -> intList.stream()
                .filter(j ->  i < j && i + j == 5)
                .map(j -> i + "," + j))
            .distinct() // Remove duplicate pairs like (2,3) and (3,2)
            .collect(Collectors.toList());

        System.out.println("Pairs with sum 5: " + pairs);
    
       
        
        
        
    }
    
    
    
}
