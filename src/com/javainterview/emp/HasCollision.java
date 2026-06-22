package com.javainterview.emp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

class EmployeeImple {
    int id;
    String name;

    EmployeeImple(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "'}";
    }

	    
    
}

public class HasCollision {
    public static void main(String[] args) {
    	 Map<String, List<EmployeeImple>> map = new HashMap<>();

         // Step 1: Add first Employee
         map.computeIfAbsent("A", k -> new ArrayList<>()).add(new EmployeeImple(100, "name"));
         // Step 2: Add second Employee
         map.computeIfAbsent("A", k -> new ArrayList<>()).add(new EmployeeImple(101, "name"));

         // Step 3: Retrieve and print all Employees for the key "A"
         List<EmployeeImple> employees = map.get("A");
         System.out.println("Employees under key 'A':");
         for (EmployeeImple emp : employees) {
             System.out.println(emp);
         }
     }
    }

