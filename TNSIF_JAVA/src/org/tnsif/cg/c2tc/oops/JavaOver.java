package org.tnsif.cg.c2tc.oops;

class Employeesalary{
	
	

    void salary(String name,int age)
    {
	System.out.println("Employee name is:" + name);
	System.out.println("Age of the Employee is:" +age);
	}
}	
class manager extends Employeesalary  {
	
	
	void salary(double salary)
	
	{
		
		System.out.println("Manager salary is:" + salary);
		
	}
}
class trainer extends Employeesalary{
	void salary(double salary)
	{
		
		System.out.println("Trainer salary is:"+ salary );
	}
}

public class JavaOver {

	public static void main(String[] args) {
		
		Employeesalary e1=new Employeesalary();
		e1.salary("Manisha", 100000);
		
		
		
		manager m1=new manager();
		m1.salary(20000);
		
		trainer t1 = new trainer();
		t1.salary(30000);
		
		
		
		
		// TODO Auto-generated method stub

	}

}
