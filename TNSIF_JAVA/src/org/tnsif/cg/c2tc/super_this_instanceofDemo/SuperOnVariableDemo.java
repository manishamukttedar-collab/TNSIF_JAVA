package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class patient{
	double consultantFee=500;
}
class InsuredPatient extends patient
{
	double consultationFee=100;
	void showFee()
	{
		System.out.println("Fee with insurance:" + consultantFee);
		System.out.println("Noraml fee:" + super.consultantFee);
	}
}
public class SuperOnVariableDemo {

	public static void main(String[] args) {
		InsuredPatient insuredpatient=new  InsuredPatient();
		insuredpatient.showFee();
		// TODO Auto-generated method stub

	}

}
