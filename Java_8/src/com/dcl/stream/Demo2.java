package com.dcl.stream;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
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
		
		 System.out.println("====================");
		 //4. WAP to display employees whose name starts with S.
		 
		 employees.stream()
		          .filter(e->e.getName().startsWith("S"))
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //5. WAP to display employees who are working in dept 30.
		 
		 employees.stream()
		          .filter(e->e.getDno()==30)
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //6. WAP to display employees who are getting sal more than 40000
		 		//but less than 60000.
		 
		 employees.stream()
		          .filter(e->e.getSal()>40000.0&&e.getSal()<60000.0)
		          .forEach(System.out::println);
		
		 System.out.println("====================");
		 //7. WAP to display the employees who are getting sal more than
		        //45000 and working as Developer.
		 
		 employees.stream()
		          .filter(e->e.getSal()>45000.0&&e.getJob().equals("Developer"))
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //8. WAP to display emp names if the emp names start with A.
		 
	//	 Function<Employee, String> f1=Employee::getName;
	//   Function<Employee, String> f1=e->e.getName();
		 employees.stream()
		          .filter(e->e.getName().startsWith("A"))
		          .map(Employee::getName)
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //9. WAP to display the emp names if the emp sal more than 40000.
		 
		 employees.stream()
		 		  .filter(e->e.getSal()>40000.0)
		 		  .map(Employee::getName)
		 		  .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //10. WAP to display the emp name and job if the emp job is Developer.
		 
		 employees.stream()
		 		  .filter(e->e.getJob().equals("Developer"))
		 		  .map(e->e.getName()+" - "+e.getJob())
		 		  .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //11. WAP to display the emp name and salary.
		 
		 employees.stream()
		          .map(e->e.getName()+" - "+e.getSal())
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //12. WAP to display the emp name, salary and annual sal(sal*12).
	
		 employees.stream()
		          .map(e->"Name : "+e.getName()+" -  Salary : "+e.getSal()+" - Annual Salary : "+e.getSal()*12)
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //13. WAP to display the first 3 character from name.
		 
		 employees.stream()
		          .map(e->e.getName().substring(0, 3))
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //14. WAP to display the first half of the name.
		 
		 employees.stream()
		          .map(e->e.getName().substring(0, e.getName().length()/2))
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //15. WAP to display the second half of the name.
		 
		 employees.stream()
		          .map(e->e.getName().substring(e.getName().length()/2))
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //16. WAP to display the first half in lower case and 
		 //    second half of name in UPPERCASE
		 
		 employees.stream()
		 		  .map(e->e.getName().substring(0, e.getName().length()/2).toLowerCase()+
		 				  e.getName().substring(e.getName().length()/2).toUpperCase())
		 		  .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //17. WAP to display the different job roles available in list.
		 
		 employees.stream()
		          .map(e->e.getJob())
		          .distinct()
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //18. WAP to display the different depts available in list.
		 
		 employees.stream()
		          .map(e->e.getDno())
		          .distinct()
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //19. WAP to display the first 3 records from list.
		 
		 employees.stream()
		          .limit(3)
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //20. WAP to display the first 5 records from list.
		 
		 employees.stream()
		          .limit(5)
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //21. WAP to display the first record from list.
		 
		 employees.stream()
		          .limit(1)
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //22. WAP to display the second record from list.
		 
		 employees.stream()
		          .skip(1)
		          .limit(1)
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //23. WAP to display the the fifth record from list.
		 
		 employees.stream()
		          .skip(4)
		          .limit(1)
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //24. WAP to display the names of the 2nd and 3rd emp.
		 
		 employees.stream()
		          .skip(1)
		          .limit(2)
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //25. WAP to display the name and job of the first 2 Developers.
		 
		 employees.stream()
		          .filter(e->e.getJob().equals("Developer"))
		          .map(e->e.getName()+" : "+e.getJob())
		          .limit(2)
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //26. WAP to display the employees record based on salary from lowest to highest 
		  //(Ascending order)
		 
		 employees.stream()
		 	      .sorted(Comparator.comparing((Employee e)->e.getSal()))
		 	      .forEach(System.out::println);
		  
		 System.out.println("====================");
		 
		 //27. WAP to display the employee records based on their job
		 // in alphabetical order.
		 
		 employees.stream()
		          .sorted(Comparator.comparing(e->e.getJob()))
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //28. WAP to display the last employee record.
		 
		 employees.stream()
		          .sorted(Comparator.comparing((Employee e)->e.getEid()).reversed())
		          .limit(1)
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //29. WAP to display the last 5 records from employee list.
		 
		 employees.stream()
		          .sorted(Comparator.comparing((Employee e)->e.getEid()).reversed())
		          .limit(5)
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //30. WAP to display the last 4th record from employee list.
		 
		 employees.stream()
		          .sorted(Comparator.comparing((Employee e)->e.getEid()).reversed())
		          .skip(3)
		          .limit(1)
		          .forEach(System.out::println);
		          
		 System.out.println("====================");      
		 
		 //31. WAP to display the second max salary.
		 
		 employees.stream()
		          .sorted(Comparator.comparing((Employee e)->e.getSal()).reversed())
		          .map(e->e.getSal())
		          .distinct()
		          .skip(1)
		          .limit(1)
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //32. WAP to display the 7th minimum salary.
		 
		 employees.stream()
		          .sorted(Comparator.comparing((Employee e)->e.getSal()))
		          .map(e->e.getSal())
		          .distinct()
		          .skip(6)
		          .limit(1)
		          .forEach(System.out::println);
		 
		 System.out.println("====================");
		 //33. WAP to display the number of employees.
		 Long count=
		 employees.stream()
		 	 	  .count();
		 System.out.println(count);
		 
		 System.out.println("====================");
		 //34. WAP to display the number of developers.
		 
		 System.out.println(
		 employees.stream()
		 		  .	filter(e->e.getJob().equals("Developer"))
		 		  .count()
				 );
		 
		 		  System.out.println("====================");
		 //35. WAP to number of employees in dept 10.
		 
		 System.out.println(
		 employees.stream()
		 		  .filter(e->e.getDno()==10)
		 		  .count()
		 		  );
		 		  
		 System.out.println("====================");
		 
		 //36. WAP to fetch all the Developer data and convert it
		 // into a List.
		 List<Employee> developers=
		 employees.stream()
		          .filter(e->e.getJob().equals("Developer"))
		          .collect(Collectors.toList());
		 System.out.println(developers);
		 
		 System.out.println("====================");
		 //37. WAP to fetch all the names of employees whose
		 //name starts with A. Store all the names in a list.
		 
		 List<String> names=
		 employees.stream()
		          .filter(e->e.getName().startsWith("A"))
		          .map(Employee::getName)
		          .collect(Collectors.toList());
		 System.out.println(names);
		 
		 System.out.println("====================");
		 //38. WAP to fetch all the eid of emps if the emp Id is
		 // even. Store all Id in a Set.
		 
		 Set<Integer> id=
		 employees.stream()
		          .filter(e->e.getEid()%2==0)
		          .map(Employee::getEid)
		          .collect(Collectors.toSet());
		 System.out.println(id);
		 
		 System.out.println("====================");
		 //39.  WAP to check whether any data is available with emp Name "Rahul".
		 
		 System.out.println(
		 employees.stream()
		          .noneMatch(e->e.getName().equals("Ranganath")));
		 
		 System.out.println("====================");
		 //40. WAP to check whether any data is available 
		 // with Dept 50.
		 
		 System.out.println(
		 employees.stream()
		          .anyMatch(e->e.getDno()==50));
		 
		 System.out.println("====================");
		 //41. WAP to check whether all the emp name starts with A.
		 System.out.println(
		 employees.stream()
		          .allMatch(e->e.getName().startsWith("A")));
		 
		 System.out.println("====================");
		 //42. WAP to obtain the first data from employees.
		 Employee e1=employees.stream()
				              .findFirst()
				              .orElse(null);
		 System.out.println(e1);
		 
		 System.out.println("====================");
		 //43. WAP to obtain the first Manager data.
		 
		 Employee e2=
		 employees.stream()
		 		  .filter(e->e.getJob().equals("Manager"))
		          .findFirst()
		          .orElse(null);
		 System.out.println(e2);
		 
		 System.out.println("====================");
		 //44. WAP to display the name of first employee.
		 
		 String name=
		 employees.stream()
		 		  .map(e->e.getName())
		          .findFirst()
		          .orElse(null);
		 System.out.println(name);
		 
		 System.out.println("====================");
		 //45. WAP to display the name and job of first Tester from
		 //employees.
		 String nameAndJob=
		 employees.stream()
		          .filter(e->e.getJob().equals("Tester"))
		          .map(e->e.getName()+" : "+e.getJob())
		          .findFirst()
		          .orElse(null);
		 System.out.println(nameAndJob);
		     
		 System.out.println("====================");
		 //46. WAP to display the employee records from each dept.
		 
		 Map<Integer, List<Employee>> map=
		 employees.stream()
                  .collect(Collectors.groupingBy(e->e.getDno()));

		 for(Integer dno:map.keySet()) {
			 List<String> empInDept=map.get(dno).stream().map(e->e.getName()).toList();
			 System.out.println(dno+" : "+empInDept);
		 }
		 
		 System.out.println("====================");
		//47. WAP to display the emp name and job in each job role.
		 Map<String, List<Employee>> map1=
		 employees.stream()
		           .collect(Collectors.groupingBy(e->e.getJob()));
		for(String job:map1.keySet()) {
			List<String>empInDept=map1.get(job).stream().map(e->e.getName()).toList();
			System.out.println(job+" "+empInDept);
		}
		
		System.out.println("====================");
		//48. WAP to display names of Developer in each dept.
		map=
		employees.stream()
		         .filter(e->e.getJob().equals("Developer"))
		         .collect(Collectors.groupingBy(e->e.getDno()));
		for(Integer dno:map.keySet()) {
		    List eL=map.get(dno).stream().map(e->e.getName()+" - "+e.getJob()).toList();
		    System.out.println(dno+" : "+eL);
		}
		
		System.out.println("====================");
		//49. WAP to display the number of Emps in each dept.
		
		Map<Integer, Long> map2=
		employees.stream()
		         .collect(Collectors.groupingBy(e->e.getDno(), Collectors.counting()));
		
		map2.forEach((dno,no)->System.out.println(dno+" : "+no));
		
		System.out.println("====================");
		
		//50. WAP to display the number of emps in each job role.
		Map<String, Long> map3=
		employees.stream()
		         .collect(Collectors.groupingBy(e->e.getJob(), Collectors.counting()));
		
		map3.forEach((job,cou)->System.out.println(job+" : "+cou));

		System.out.println("====================");
		
		//51. WAP to display the maximum salary in each job role.
		
		Map<String, Optional<Employee>> map5=
		employees.stream()
		         .collect(Collectors.groupingBy(e->e.getJob(), 
		        		 						Collectors.maxBy(Comparator.comparing(e->e.getSal()))));
	//	map5.forEach((job,o)->System.out.println(job+" : "+o.orElse(null)));
		for(String job:map5.keySet()) {
		//	Optional<Employee> o=map5.get(job);
		//	Employee e=o.orElse(null);
		//	System.out.println(job+" : "+e.getSal());
			System.out.println(job+" : "+map5.get(job).orElse(null).getSal());
		}
		

		System.out.println("====================");
		
		//52. WAP to display minimum salary in each dept.
		
		Map<Integer, Optional<Employee>> minSal=
		employees.stream()
		         .collect(Collectors.groupingBy(e->e.getDno(), Collectors.minBy(Comparator.comparing(e->e.getSal()))));
		
		for(Integer dno:minSal.keySet()) {
			System.out.println(dno+" : "+minSal.get(dno).orElse(null).getSal());
		}
		

		System.out.println("====================");
		
		//53. WAP to display min salary in each job role.
		
		//54. WAP to display max salary in each job role.
		
		
	}
}

