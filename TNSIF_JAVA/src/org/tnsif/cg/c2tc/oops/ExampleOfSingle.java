package org.tnsif.cg.c2tc.oops;

class Employee{
	String name = "Manisha";
	int age = 12 ;
	String department = "HCM";
	
	void showEmployee()
	{
		System.out.println("employee name is registered");
		System.out.println("Name:" + name);
		System.out.println("Age :" + age);
		System.out.println("Department:"  + department);
		
	}
	
}
class Manager extends Employee{
	int bonus = 1200;
	String departmentname = "HR";
	void showManager()
	{
		System.out.println("Bonus:" + bonus);
		System.out.println("Departmentname:" + departmentname );
		
	}
}




public class ExampleOfSingle {

	public static void main(String[] args) {
		Manager emp1=new Manager();
		emp1.showEmployee();
		System.out.println("He is part of org");
		emp1.showManager();
		System.out.println("Salary is hiked");
		
		
		
		
		
		// TODO Auto-generated method stub

	}

}
