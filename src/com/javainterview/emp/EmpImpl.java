package com.javainterview.emp;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmpImpl {
		 public static List<Employee> getEmployeeList() {
		        return Arrays.asList(
		            new Employee(1, "Alice", "Engineering", 7500, LocalDate.of(2017, 5, 10)),
		            new Employee(2, "Bob", "HR", 6000, LocalDate.of(2018, 7, 12)),
		            new Employee(3, "Charlie", "Sales", 8200, LocalDate.of(2016, 3, 25)),
		            new Employee(4, "David", "Engineering", 9300, LocalDate.of(2019, 11, 30)),
		            new Employee(5, "Eve", "Engineering", 5600, LocalDate.of(2020, 2, 20)),
		            new Employee(6, "Frank", "Sales", 6200, LocalDate.of(2015, 8, 8)),
		            new Employee(7, "Grace", "HR", 7200, LocalDate.of(2017, 4, 5)),
		            new Employee(8, "Hannah", "Sales", 9800, LocalDate.of(2020, 1, 15)),
		            new Employee(9, "Ian", "Engineering", 5000, LocalDate.of(2020, 7, 2)),
		            new Employee(10, "Jack", "HR", 8000, LocalDate.of(2016, 9, 14)),
		            new Employee(10, "Himanshu", "Herculas", 8000, LocalDate.of(2016, 9, 14))
		        );
		 }
	
		 public static void main(String[] args) {
			     //filter of grouping
			     //System.out.println("getting result====>>" + getEmployeeList());
			     // Find the highest salary in each department among the filtered employees.

			 Map<Object, Object> resultList = getEmployeeList().stream()
			   .collect(Collectors.groupingBy(Employee::getDepartment,
					   Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))))

			  .entrySet().stream()
			        .collect(Collectors.toMap(t-> t.getKey(), t->t.getValue().stream().map(Employee::getName).toList()));
			 
			 System.out.println("getting result====>>" + resultList);
			 
			 Map<Object, Object> resultList1 =	 getEmployeeList()
			 .stream().
			 collect(Collectors.groupingBy(Employee::getDepartment,
					 Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))))
			   .entrySet().stream().collect(Collectors.toMap(t->t.getKey(), t-> t.getValue().stream().map(Employee::getName).toList()));
			
			 System.out.print("result====>> " + resultList1 );
			 
		}

}
