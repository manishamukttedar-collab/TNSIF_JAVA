package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class Patient1
{
	String patientId;
	String name;
	Patient1(String patientId,String name)
	{
		this.patientId=patientId;
		this.name=name;
		System.out.println("Patient Constructor:" +name);
	}
}
class Insurance extends Patient1
{
	String insuranceCompany;
	Insurance (String patientId,String name,String insuranceCompany)
	{
		super(patientId,name);
		this.insuranceCompany=insuranceCompany;
		System.out.println("Child constructor : Insurance linked to" + insuranceCompany);
		
		
	}
	void showDetails()
	{
		System.out.println("PatientId:" +patientId);
		System.out.println("Name :"+name);
		System.out.println("Insurance :"+insuranceCompany);
		
	}
	
	
	
}

public class SuperOnConstructor {

	public static void main(String[] args) {
		Insurance  insured = new Insurance ("P201","Suresh","Star Health");
		 insured.showDetails();
		 
		
		
		// TODO Auto-generated method stub

	}

}
