package org.tnsif.cg.c2tc.userdefinedinput;

import java.util.Scanner;

public class ScannerCharDemo {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("please enter the string");
		char ch=input.next().charAt(2);
		System.out.println("The second character of the string  - "  +ch);
		input.close();
		
		
		
		
		// TODO Auto-generated method stub

	}

}
