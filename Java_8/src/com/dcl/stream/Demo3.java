package com.dcl.stream;

import java.util.Optional;

public class Demo3 {

	public static void main(String[] args) {
		
		//How to add the data inside Optional Class.
		//of(T t)
		
	//	Optional<String> o1=Optional.of();
		Optional<String> o2=Optional.ofNullable(null);
		
		//How to get the data from Optional Class.
		
	//	String a=o1.get();
	//  String b=o1.orElse();
	//	System.out.println(a);
		
		String b=o2.orElseThrow(()->new RuntimeException("No data found!"));
		System.out.println(b);
		
		//To validate thether data is available or not
		
		//o1.isPresent()-> true, else false
		//o1.isEmpty()-> true, if not empty false.
	}
}
