package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class patient1
{
	String patientId="P201";
	String name = "Suresh";
	
	void showBill()
	{
		System.out.println("Patient1 ID:" +patientId);
		System.out.println("Name:" +name);
		
	}
}
class InsuredPatient3 extends patient1
{
	String insuranceCompany = "Star Health";
	
	void showBill()
	{
		super.showBill();
		System.out.println("Insurance Company:" + insuranceCompany);
	}
	
}

	



public class SuperOnDemo {

	public static void main(String[] args) {
		InsuredPatient3 p1 = new InsuredPatient3();
		p1.showBill();
		
		// TODO Auto-generated method stub

	}

}
