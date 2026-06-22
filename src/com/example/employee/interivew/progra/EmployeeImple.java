package com.example.employee.interivew.progra;

import java.util.List;

public class EmployeeImple {
		public static void main(String[] args) {
		EmployeeProgram program = new EmployeeProgram();
	    List<Employee> empList =	EmployeeUtil. getEmpList();
	 // How Many Male and Female Employee are there in the organization
	    program.groupEmployeesByGender(empList);

	    // Print The Name of All The Department in the Organization
	    program.getAllNameByDepartment(empList);

	    // What is the Average Age of Male and Female Employees
	    program.getAverageAge(empList);

	    // Get the details of highest paid employee in the organization
	    program.getHighestPaidEmp(empList);

	    // Get the names of all employees who have joined after 2015
	    program.getEmployeesJoinedAfter2015(empList);

	    // Count the number of employees in each department?
	    program.countEmployeesByDepartment(empList);

	    // What is the average salary of each department?
	    program.getAverageSalaryByDepartment(empList);

	    // Get the details of youngest male employee in product development department
	    program.getYoungestMaleEmployeeInProductDevelopment(empList);

	    // Who has the most working experience in the organization
	    program.getMostExperiencedEmployee(empList);

	    // How many male and female employees are there in sales and marketing team
	    program.getGenderCountInSalesAndMarketing(empList);

	    // What is the average salary of male and female employees
	    program.getAverageSalaryByGender(empList);

	    // List down the names of all employees in each department
	    program.getEmployeeNamesByDepartment(empList);

	    // What is the average salary and total salary of the whole organization
	    program.getOrganizationSalaryStatistics(empList);

	    // Separate employees younger or equal to 25 years form those employee who are older than 25 years?
	    program.partitionEmployeesByAge(empList);

	    // Who is the oldest employee in the organization? what is his age and which department he belongs to?
	    program.getOldestEmployee(empList);
	    
	    //6. You have an employee class having id age name salary. 
	    //First sort using name if name is same then id else age else salary using java 8.
        program.sortingEachEmpValue(empList);
        
        //

	    
	    
	     
	     
	     

	}

}
