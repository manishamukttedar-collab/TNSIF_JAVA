package org.tnsif.cg.c2tc.interfacedemo;

public class InterfaceDemo {

	public static void main(String[] args) {
		Bank bank1 = new SBI();
		Bank bank2 = new HDFC();
		
		bank1.deposit(3000);
		bank2.withdraw(2000);
		System.out.println("SBI interest :" +bank1.getInterestRate()+"%");
		
		System.out.println("------------");
		
		bank1.deposit(3000);
		bank2.withdraw(1000);
		System.out.println("HDFC interest :" +bank1.getInterestRate()+"%");
		
		

	}

}
