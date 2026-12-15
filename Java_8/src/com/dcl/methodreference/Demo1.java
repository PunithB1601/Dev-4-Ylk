package com.dcl.methodreference;

import java.util.function.Function;

import com.dcl.functionalinterface.Employee;

public class Demo1 {

	public Integer getLength(String a) {
		return a.length();
	}
	
	public static String obtainFirst3Char(String b) {
		return b.substring(0,3);
	}
	
	public String fetchName(Employee e) {
		return e.getName();
	}
	
	public static void main(String[] args) {
		
		//1. Obtain length of given string.
		Demo1 d=new Demo1();
		Integer len1=d.getLength("Mohan");
		System.out.println(len1);
		
		System.out.println("===================");
		
	//	Function<String, Integer> f1=(a)->a.length();
		
		Function<String, Integer> f1=String::length;
		Integer len2=f1.apply("Mohan");
		System.out.println(len2);
		
		System.out.println("====================");
	//	Function<String, Integer> f2=(a)->d.getLength(a);
		Function<String, Integer> f2=d::getLength;
		Integer len3=f2.apply("Mohan");
		System.out.println(len3);
		
	//	Function<String, String> f3=(a)->Demo1.obtainFirst3Char(a);
		Function<String, String> f3=Demo1::obtainFirst3Char;
		String name=f3.apply("Varun");
		System.out.println(name);
		
		
	//	Function<Employee, String> f4=e->d.fetchName(e);
		Function<Employee, String> f4=d::fetchName;
		String fname=f4.apply(new Employee(1, "Rahul", "Dev", 10000.0, 20));
		System.out.println(fname);
		
		Function<Employee, String> f5=Employee::getName;
		name=f5.apply(new Employee(1, "Ramya", "Tester", 20000.0, 20));
		System.out.println(name);
		
	}
	
	
}
