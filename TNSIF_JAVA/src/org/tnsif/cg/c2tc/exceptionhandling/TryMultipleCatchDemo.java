package org.tnsif.cg.c2tc.exceptionhandling;

public class TryMultipleCatchDemo {

	public static void main(String[] args) {
		
		int number[] = new int [4];
		//number[9]=50/0;
		
		try
		{
			number[9]=50/0;
		}catch (ArithmeticException e)
		{
			System.out.println("ArithmeticException" + e);
		}catch (ArrayIndexOutOfBoundsException e)
		{
			System.out.println("ArrayIndexOutOfBoundsException" +e);
			
		}
				
		// TODO Auto-generated method stub

	}

}
