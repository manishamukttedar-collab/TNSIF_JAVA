package org.tnsif.cg.c2tc.string;

public class StringDemo1 {

	public static void main(String[] args) {
		
		String s1  = "Hello World";
		String s2 = "Hello World";
		String s3 = "Welcome";
		String s4 = new String("Welcome");
		String s5 = "Welcome";
		
		
			if(s1==s3 || s3==s4)
			{
				System.out.println("Both are pointing to same object");
			}
			else
			{
				System.out.println("Both are not pointing to same object");
			}
		
		
		
		// TODO Auto-generated method stub

	}

}
