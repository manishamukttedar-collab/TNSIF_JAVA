package org.tnsif.cg.c2tc.collections;

class Leaders implements Comparable<Leaders>
{
	String name;
	int age ;
	
	Leaders(String name,int age)
	{
		this.name=name;
		this.age=age;
	}
	
	void display()
	{
		System.out.println("name:" +name + "age:" +age);
	}

	@Override
	public int compareTo(Leaders o) {
		// TODO Auto-generated method stub
		return 0;
	}
	
	
	
	
	
}






public class Comparator1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
