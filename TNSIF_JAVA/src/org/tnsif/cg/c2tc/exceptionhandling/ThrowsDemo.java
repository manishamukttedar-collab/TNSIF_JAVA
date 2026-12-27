package org.tnsif.cg.c2tc.exceptionhandling;

public class ThrowsDemo {
	
	void print()
	{
		System.out.println("hello world");
	}
	void fileReading()  throws ClassNotFoundException
	{
		System.out.println("File not found ");
	}
	void division() throws ArithmeticException,ClassNotFoundException
	{
		System.out.println("Can't divide by zero");
	}
	
	
	

	public static void main(String[] args) {
		ThrowsDemo obj = new ThrowsDemo();
		obj.print();
		
		try
		{
			obj.fileReading();
		}catch(Exception e)
		{
			System.out.println(e);
		}
		try
		{
			obj.division();
		}catch(ArithmeticException e)
		{
			System.out.println(e);
		}catch(ClassNotFoundException e)
		{
			System.out.println(e);
		}		
		
	}

}
