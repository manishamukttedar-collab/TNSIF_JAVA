package org.tnsif.cg.c2tc.oops;

class Employee8
{
	int employeeId;
	String employeeName;
	String department;
	double salary;
	
	Employee8()
	{
		
	}
	
	Employee8(int employeeId, String employeeName)
	{
		this.employeeId=employeeId;
		this.employeeName=employeeName;
	}
	Employee8(int employeeId, String employeeName,String department)
	{
		this.employeeId=employeeId;
		this.employeeName=employeeName;
		this.department=department;
		
	}
	Employee8(int employeeId, String employeeName,String department,	double salary)
	{
		this.employeeId=employeeId;
		this.employeeName=employeeName;
		this.department=department;
		this.salary=salary;
		
	}
	void displayDetails()
	{
		System.out.println("EmployeeID:" +employeeId);
		System.out.println("EmployeeName:" +employeeName);
		System.out.println("Department:" +department);
		System.out.println("Salary:" +salary);
		System.out.println("-----------------");
	}

	
	
	
}


public class ConstructorOverLoadingDemo {

	public static void main(String[] args) {
		
		
		Employee8 emp1=new Employee8();
		Employee8 emp2=new Employee8(101,"Manisha","Sales");
		Employee8 emp3=new Employee8(101,"Anu");
		Employee8 emp4=new Employee8(105,"Riya","HR",20000);
		
		
		emp1.displayDetails();
		emp2.displayDetails();
		emp3.displayDetails();
		emp4.displayDetails();
		
		// TODO Auto-generated method stub

	}

}
