package org.tnsif.cg.c2tc.interfacedemo;

public class HDFC implements Bank{
	


	double balance = 2000;
	

	@Override
	public void deposit(double amount) {
		balance = balance+amount;
		System.out.println("HDFC : deposit " + amount + "Balance : " +balance);
		
	}

	@Override
	public void withdraw(double amount) {
		balance = balance-amount;
		System.out.println("HDFC: withDraw" + amount + "Balance :" +balance);
		
		
	}

	@Override
	public double getInterestRate() {
		
		return 3.5;
	}

	
}

