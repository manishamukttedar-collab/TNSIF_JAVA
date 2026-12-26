package org.tnsif.cg.c2tc.finalkeyword;

 class Bank
{
	final void showBankRules()
	{
		System.out.println("Rule : minium balance rs.1000");
	}
	void interest()
	{
		System.out.println("Bank interest : 4%");
	}
}
class SavingsAccount extends Bank
{
	void interest()
	{
		System.out.println("Savings interest : 6%");
		
	}
	
}

public class FinalOnMethod {

	public static void main(String[] args) {
		SavingsAccount savings = new SavingsAccount();
		savings.showBankRules();
		savings.showBankRules();
		savings.interest();
		

	}

}
