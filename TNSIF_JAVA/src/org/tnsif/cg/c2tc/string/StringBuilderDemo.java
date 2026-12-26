package org.tnsif.cg.c2tc.string;

public class StringBuilderDemo {

	public static void main(String[] args) {
		
		StringBuilder s1 = new StringBuilder ("Inital value");
		
		s1.append("Middle value");
		s1.insert(2,"inserted in 3rd position");
		s1.replace (3,8,"replaced");
		s1.delete(2, 6);
		s1.reverse();
		
		System.out.println(s1);
		System.out.println("FinalStringBuilder:" + s1.toString());
		
		
		

	}

}
