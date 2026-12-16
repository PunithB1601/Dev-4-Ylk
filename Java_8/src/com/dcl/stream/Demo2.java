package com.dcl.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

import com.dcl.functionalinterface.Employee;

public class Demo2 {

	public static void main(String[] args) {
		
		List<Employee> employees=new ArrayList<Employee>();

		employees.add(new Employee(1, "Rahul", "Developer", 45000.0, 10));
		employees.add(new Employee(2, "Priya", "Tester", 35000.0, 20));
		employees.add(new Employee(3, "Arun", "Manager", 65000.0, 10));
		employees.add(new Employee(4, "Sneha", "HR", 40000.0, 30));
		employees.add(new Employee(5, "Kiran", "Developer", 50000.0, 10));
		employees.add(new Employee(6, "Meena", "Accountant", 38000.0, 40));
		employees.add(new Employee(7, "Vijay", "Tester", 36000.0, 20));
		employees.add(new Employee(8, "Pooja", "Manager", 70000.0, 30));
		employees.add(new Employee(9, "Ramesh", "Developer", 55000.0, 10));
		employees.add(new Employee(10, "Divya", "HR", 42000.0, 30));
		employees.add(new Employee(11, "Suresh", "Accountant", 39000.0, 40));
		employees.add(new Employee(12, "Ananya", "Developer", 60000.0, 10));
		employees.add(new Employee(13, "Manoj", "Tester", 37000.0, 20));
		employees.add(new Employee(14, "Deepa", "Manager", 75000.0, 30));
		employees.add(new Employee(15, "Ajay", "Accountant", 41000.0, 40));
		
		//1. WAP to display all the data from employees.
		employees.stream()
				 .forEach(System.out::println);
		
		/**filter()-> filter() is used to filter the elements based on
		 * 		      given condition.
		 *         -> It takes Predicate<> as a parameter.
		 *         -> Return type of filter() is Stream.
		 * 
		 * **/
		 System.out.println("====================");
		 
		 //2. WAP to display employees if the emp is working as Developer.
		 
	/**	 Stream<Employee> s1=employees.stream();  // list -> stream
		 Predicate<Employee> p=e->e.getJob().equals("Developer"); //create a predicate
		 Stream<Employee> s2=s1.filter(p); //pass that condition as arg to filter()
		 s2.forEach(System.out::println); //iterate the data.
	**/	 
		 employees.stream()
		 		  .filter(e->e.getJob().equals("Developer"))
		 		  .forEach(System.out::println);
		 
		 System.out.println("====================");
		 
		//3. WAP to display employees if emp sal is more than 50000.
		 
		 employees.stream()
		          .filter(e->e.getSal()>50000.0)
		          .forEach(System.out::println);
		
		 //4. WAP to display employees whose name starts with S.
		 
		 //5. WAP to display employees who are working in dept 30.
		 
		 //6. WAP to display employees who are getting sal more than 40000
		 		//but less than 60000.
		
	}
}
