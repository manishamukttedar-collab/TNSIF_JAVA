package org.tnsif.cg.c2tc.exceptionhandling;

public class StringIndexOutOfBoundException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "Hello";
		
		try
		{
			char ch = str.charAt(5);
			System.out.println(ch);
			
		}catch
		(Exception e)
		{
			System.out.println(e);
		}
		
		

	}

}
