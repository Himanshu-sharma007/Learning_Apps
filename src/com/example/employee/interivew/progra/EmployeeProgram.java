package com.example.employee.interivew.progra;

import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeProgram {

	public void groupEmployeesByGender(List<Employee> empList) {
		Map<String, Long> mapToObject = empList
				           .stream()
				           .collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
		System.out.println("Count male and female in org {} " + mapToObject);
	}

	public void getAllNameByDepartment(List<Employee> empList) {
		List<String> isDepartmentName = empList
				                        .stream()
				                        .map(Employee::getDepartment).toList();
		System.out.println("All the department Name {} " + isDepartmentName);

	}

	public void getAverageAge(List<Employee> empList) {
		Map<String, Double> isAverageAge = empList
				 .stream()
			     .collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getAge)));
		System.out.println("Average Age both Gender {} " + isAverageAge);
	}

	public void getHighestPaidEmp(List<Employee> empList) {
		Double highestSalary = empList
				               .stream()
				               .map(Employee::getSalary)
				               .sorted(Comparator.reverseOrder())
				               .findFirst()
				               .get();
		empList
		.stream()
		.max(Comparator.comparingDouble(Employee::getSalary))
		.ifPresent(result -> 
		     System.out.println("highest Employee details " + result));
		     System.out.println("highest salary " + highestSalary);
    	}

	public void getEmployeesJoinedAfter2015(List<Employee> empList) {
		List<String> nameList = empList
				                .stream()
				                .filter(DOJ -> DOJ.getYearOfJoining() > 2015)
				                .map(Employee::getName)
				                .toList();
         	      	System.out.println("name of list {} " + nameList);
	}

	public void countEmployeesByDepartment(List<Employee> empList) {
		Map<String, Long> countEmployeeDepartment = empList
				.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
		System.out.println("Count the Employee in each department {} " + countEmployeeDepartment);
	}

	public void getAverageSalaryByDepartment(List<Employee> empList) {
		Map<String, Double> averageSalaryDepartment = empList.stream().collect(
				Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
		System.out.println("each department ave salary {} " + averageSalaryDepartment);
	}

	public void getYoungestMaleEmployeeInProductDevelopment(List<Employee> empList) {
		empList.stream()
				.filter(department -> department.getGender() == "Male"
						&& department.getDepartment() == "Product Development")
				.sorted(Comparator.comparing(Employee::getAge)).limit(1).forEach(t -> {
					System.out.println("youngest Employee {} " + t);
				});
	}

	public void getMostExperiencedEmployee(List<Employee> empList) {
		empList.stream().max(Comparator.comparingInt(Employee::getYearOfJoining).reversed()).ifPresent(details -> {
			System.out.println("Most Exp Employee " + details);
		});
	}

	public void getGenderCountInSalesAndMarketing(List<Employee> empList) {
		Map<String, Long> countGender = empList.stream().filter(t -> t.getDepartment() == "Sales And Marketing")
				.collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
		System.out.println("Gender counter male and female " + countGender);
	}

	public void getAverageSalaryByGender(List<Employee> empList) {
		empList.stream()
				.collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getSalary)));
	}

	public void getEmployeeNamesByDepartment(List<Employee> empList) {
		empList.stream().collect(Collectors.groupingBy(Employee::getDepartment,
				Collectors.mapping(Employee::getName, Collectors.toList()))).forEach((t, u) -> {
					System.out.println("Department {} " + t + " Names {} " + u);
				});
	}

	public void getOrganizationSalaryStatistics(List<Employee> empList) {
		DoubleSummaryStatistics statistics = empList
				                              .stream()
				                              .collect(Collectors.summarizingDouble(Employee::getSalary));
		System.out.println(" Average result {} " + statistics.getAverage());
		System.out.println(" Total Sum {} " + statistics.getSum());
	}

	public void getOldestEmployee(List<Employee> empList) {
		Integer srtList =  empList
				           .stream()
				           .map(Employee::getAge)
				           .sorted(Comparator.reverseOrder())
				           .limit(1).findFirst()
				           .get();
		System.out.println("oldest Employee {} " + srtList);
	}

	public void partitionEmployeesByAge(List<Employee> empList) {
		empList
		.stream()
		.collect(Collectors.partitioningBy(t -> t.age > 25))
		.forEach((t, u) -> {
			System.out.println(" Younger {} " + t + " list" + u);
		});
	}

	public void sortingEachEmpValue(List<Employee> empList) {
		empList.stream().sorted(
	            Comparator.comparing(Employee::getName)
	            .thenComparing(Employee::getId)
	            .thenComparing(Employee::getAge)
	            .thenComparing(Employee::getSalary)
	        ).toList().forEach(System.out::println);;
		}
}
