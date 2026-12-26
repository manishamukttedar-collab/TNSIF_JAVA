package org.tnsif.cg.c2tc.statickeyworddemonstration;

class Student 
{
	static String collegename = "TNSIF";
	static int totalStudent = 0;
	String name;
	
	Student(String name)
	{
		this.name=name;
		totalStudent++;
	}
	void show()
	{
		System.out.println("Name : "+name+" "+" &CollegeName :"+collegename);
	}
	
}




public class StaticOnVariable {

	public static void main(String[] args) {
		
		Student student1 = new Student("Manisha");
		Student student2 = new  Student("Bhuvi");
		
		student1.show();
		student2.show();
		
		System.out.println("Total Student :" +Student.totalStudent);
		
		
		
				
		// TODO Auto-generated method stub

	}

}
