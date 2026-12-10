package com.dcl.interfaceenhancement;

interface Bank {
	
	void deposit();
	
	void withdraw();
	
	void balance();
	
	static void rbiGuideLines() {
		System.out.println("RBI have given rules");
	}
	
	default void trade() {
		System.out.println("Trading is available");
	}
	
}

class Hdfc implements Bank {

	@Override
	public void deposit() {
		System.out.println("Amount deposited in Hdfc");
		
	}

	@Override
	public void withdraw() {
		System.out.println("Amount wthdraw in Hdfc");
		
	}

	@Override
	public void balance() {
		System.out.println("Bal chk in Hdfc");
		
	}
	
}

class AxisBank implements Bank {

	@Override
	public void deposit() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void withdraw() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void balance() {
		// TODO Auto-generated method stub
		
	}
	
}

class BoB implements Bank {

	@Override
	public void deposit() {
		System.out.println("Amount deposited in BoB");
		
	}

	@Override
	public void withdraw() {
		System.out.println("Amount withdrawn in BoB");
	}

	@Override
	public void balance() {
		System.out.println("Balance checked in BoB");
	}
	
}

class Icici implements Bank {

	@Override
	public void deposit() {
		System.out.println("Amount deposited in Icici");
	}

	@Override
	public void withdraw() {
		System.out.println("Amount withdrawn in Icici");
	}

	@Override
	public void balance() {
		System.out.println("Checked the bal in Icici");
	}
	
	@Override
	public void trade() {
		System.out.println("Trading is available in Icici");
	}
	

}



public class Demo1 {

	public static void main(String[] args) {
		
		Bank b1=new BoB();
		Bank b2=new Icici();
		Bank b3=new Hdfc();
		
		b1.balance();
		b1.deposit();
		b1.withdraw();
		b1.trade();
		Bank.rbiGuideLines();
		
		b2.balance();
		b2.deposit();
		b2.withdraw();
		b2.trade();
	}
}
