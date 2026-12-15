package com.dcl.functionalinterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Predicate1 {

	public static void main(String[] args) {
		
		List<String> names=Arrays.asList("Ramu","Ravi","Anil","Kiran","Prajwal","Rakshith","Sanjay","Sagar");
		
		//1. To display the names which start with R.
			Predicate<String> p1=(name)->name.startsWith("R");
			for(String name:names) {
				if(p1.test(name)) {
					System.out.println(name);
				}
			}
		System.out.println("=============================");
			
		//2. To display the names which contains atleast 5 characters.
			Predicate<String> p2=(name)->name.length()>=5;
			for(String name:names) {
				if(p2.test(name)) {
					System.out.println(name);
				}
			}
		
	}
}
