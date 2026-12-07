package com.dcl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;
import java.util.Stack;
import java.util.Vector;

public class Demo1 {

	public static void main(String[] args) {
	
		Stack<Integer> s=new Stack();
		
		s.add(1);
		s.add(5);
		s.add(4);
		s.add(3);
		s.add(3);
		
		System.out.println(s);
		s.pop();
		s.push(2);
		s.remove(3);
		System.out.println(s.peek());
		System.out.println(s);
		
	}
}
