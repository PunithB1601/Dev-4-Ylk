package com.dcl.functionalinterface;

import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class Consumer1 {

	public static void main(String[] args) {
	/**	
		Consumer<String> c1=(a)->System.out.println(a);
		c1.accept("Rahul");
		
		
		Supplier<Employee> s1=()->new Employee(1,"Neha","CEO",50000.0,10);
		Employee e1=s1.get();
		System.out.println(e1);
	**/
		
		//Obtain the length(Integer) of the given string.
		Function<String, Integer> f1=(name)->name.length();
		
		Integer len=f1.apply("Modi");
		System.out.println(len);
		
		Function<String,Integer> f2=(num)->Integer.parseInt(num);
		Integer i=f2.apply("100");
		System.out.println(i);
		
		//
		
		
		
	}
}
