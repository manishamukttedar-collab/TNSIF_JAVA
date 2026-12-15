package org.tnsif.cg.c2tc.oops;

class BankAccount1
{
	double balance = 50000;
	void checkBalance()
	{
		System.out.println("Balance:" +balance);
	}
	
}
class LoanAmount extends BankAccount1
{
	double calculateInterest(double loanAmount,double rate)
	{
		return loanAmount*rate/100;
	}
}
class HomeLoanAoumt extends LoanAmount
{
	void calculateTotal(double loanAmount ,double interest)
	{
		double total = loanAmount+interest;
		System.out.println("Loan Amount:" + loanAmount);
		System.out.println("Interest:" + interest);
		System.out.println("Total Amount:" + total);
	}
	
}

public class MultiLevelInheritance {

	public static void main(String[] args) {
		HomeLoanAoumt obj = new HomeLoanAoumt();
		double interest = obj.calculateInterest(100000,4);
		
		
		obj.calculateTotal(100000, interest);
		
		
		
		obj.checkBalance();
		
		
		
		// TODO Auto-generated method stub

	}

}
