package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class Person
{
	private String name;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	private int age;
	
	void displayDetails()
	{
		System.out.println("Name:" + name);
		System.out.println("Age:" +age);
	}
	
}


public class ThisDemo {

	public static void main(String[] args) {
		Person p1 =new Person();
		p1.setName("Manisha");
		p1.setAge(24);
		
		Person p2 =new Person();
		p2.setName("Anushika");
		p2.setAge(22);
		
		System.out.println("First Person Detials");
		p1.displayDetails();
		
		System.out.println("Second Person Detials");
		p2.displayDetails();
		
	
		
		
		
		
		// TODO Auto-generated method stub

	}

}
