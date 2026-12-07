package com.dcl;

import java.util.Random;

public class RandomTest {

	public static void main(String[] args) {
		
		Random r=new Random();
		Integer nu=r.nextInt(101);
		System.out.println(nu);
		
	}
}
