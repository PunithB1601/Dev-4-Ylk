package com.dcl.functionalinterface;

@FunctionalInterface
interface F1{
	Integer length(String a);  //Gives the length of given string
}

@FunctionalInterface
interface F2{
	Integer add(int a, int b);  //Add the given two num.
}

@FunctionalInterface
interface F3{
	String getFirst3Char(String a); //to get first 3 char from given name
}

@FunctionalInterface
interface F4{
	String checkOddOrEven(Integer n); //check whether given num is odd or even
}

public class Demo2 {

	public static void main(String[] args) {
		//F1 f=new F1Impl();
		F1 f1=a->a.length();
		F2 f2=(a,b)->a+b;
		F3 f3=(a)->a.substring(0, 3);
		F4 f4= (n)->{
				if(n%2==0) {
					return "even";
				}else {
					return "odd";
				}
		};
		
		F4 f5=n->n%2==0?"even":"odd";
		
		Integer len=f1.length("Rahul");
		System.out.println(len);
		System.out.println("----------");
		
		Integer a=f2.add(10, 20);
		System.out.println(a);
		System.out.println("----------");
		
		String b=f3.getFirst3Char("Akash");
		System.out.println(b);
		System.out.println("----------");
		
		String c=f4.checkOddOrEven(10);
		System.out.println(c);
		System.out.println("----------");
		
		String d=f5.checkOddOrEven(7);
		System.out.println(d);
		
		
		
	}
}
