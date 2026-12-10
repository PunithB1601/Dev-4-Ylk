package com.dcl.functionalinterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Demo3 {

	public static void main(String[] args) {
		
		//1. To check the given number is even or odd.
		List<Integer> iList=Arrays.asList(1,2,3,4,7,5,10,17,31);
		
		Predicate<Integer> p=(n)->n%2==0;
		
		for(Integer i:iList) {
			boolean res=p.test(i);
			if(res) {
				System.out.println(i+"- even");
			}
			else {
				System.out.println(i+"- odd");
			}
		}
	}
	
}
