package com.dcl.stream;

import java.io.PrintStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class Demo1 {

	public static void main(String[] args) {

		//To create a Stream,
		//1. of()
		//2. stream()
		
		//1st appraoch
		Stream<Integer> s1=Stream.of(1,2,3,4,5,6,7,0,45,78,32,1,46);
		
		//2nd Approach
		List<Integer> iList=Arrays.asList(1,4,6,7,9,3,4,6,2);
		Stream<Integer> s2=iList.stream();
		
	}
}
