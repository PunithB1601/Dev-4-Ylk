package com.dcl.functionalinterface;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;

public class Predicate2 {

	public static void main(String[] args) {
		
		List<Employee> employees = new ArrayList();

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
	
		//1. WAP to display the employee if the emp Id is 14.
		Predicate<Employee> p1=(e)->e.getEid()==14;
		for(Employee e:employees) {
			if(p1.test(e)) {
				System.out.println(e);
			}
		}
		
		System.out.println("===============================================");
		
		//2. WAP to display the employee if the emp sal is more than 40000.
		Predicate<Employee> p2=(e)->e.getSal()>40000;
		
		for(Employee e:employees) {
			if(p2.test(e)) {
				System.out.println(e);
			}
		}
		
		System.out.println("===============================================");
		//3. WAP to display the employees if the emp belongs to dno 40.
		Predicate<Employee> p3=(e)->e.getDno()==40;
		for(Employee e:employees) {
			if(p3.test(e)) {
				System.out.println(e);
			}
		}
		
		System.out.println("===============================================");
		
		//4. WAP to display the employees if the emp name starts with P.
		Predicate<Employee> p4=(e)->e.getName().startsWith("P");
		for(Employee e:employees) {
			if(p4.test(e)) {
				System.out.println(e);
			}
		}
		
		System.out.println("===============================================");
		//5. WAP to display the employees if the emp job is Developer 
		   // and getting salary more than 35000.
		Predicate<Employee> p5=(e)->e.getJob().equalsIgnoreCase("Developer")
				&&e.getSal()>35000.0;
				
				for(Employee e:employees) {
					if(p5.test(e)) {
						System.out.println(e);
					}
				}
				
			
				System.out.println("===============================================");
		//6. WAP to give all the employee sal raised by 10% hike.
				
				Function<Double, Double> f1=(a)->a+a*0.1;
				
				for(Employee e:employees) {
					Double newSal=f1.apply(e.getSal());
					e.setSal(newSal);
					System.out.println(e);
				}
			
				System.out.println("===============================================");
		//7. WAP to display the employee data where name must be 
				//displayed in uppercase
				
				Function<String, String> f2=(a)->a.toUpperCase();
				
				for(Employee e:employees) {
					String newNames=f2.apply(e.getName());
					e.setName(newNames);
					System.out.println(e);
				}
				
				System.out.println("===============================================");
		//8. WAP to display the employee Data. Give 5% hike if they are
				//working as Developer or Manager.
				
			Predicate<Employee> p6=(e)->e.getJob().equals("Developer")||e.getJob().equals("Manager");
			
			Function<Employee, Double> f3=(e)->e.getSal()+e.getSal()*0.05;
				
			for(Employee e:employees) {
				if(p6.test(e)) {
					Double hike=f3.apply(e);
					e.setSal(hike);
					System.out.println(e);
				}
			}
			
			
	}
}
