package org.tnsif.cg.c2tc.userdefinedinput;

import java.util.Scanner;



public class ScannerALLTheMethods {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your name");
		String name =scan.nextLine();
		System.out.println("Enter your age");
		int age = scan.nextInt();
		System.out.println("Enter your Height");
		float Height = scan.nextFloat();
		System.out.println("Are you Student");
		boolean is_student=scan.nextBoolean();
		System.out.println("Enter your aadhar number");
		long aadhar = scan.nextLong();
		scan.nextLine();
		System.out.println("Enter your favourite teacher");
		String teacher = scan.nextLine();
		System.out.println("Enter your Hobby");
		String hobby = scan.nextLine();
		System.out.println("Enter your daily time in a minute ");
		byte readingTime = scan.nextByte();
		System.out.println("Enter your CGPA");
		double cgpa = scan.nextDouble();
		System.out.println("Enter the number of siblings");
		short siblings = scan.nextShort();
		
		System.out.println("Student information");
		System.out.println("Name:" +name);
		System.out.println("Age:" +age);
		System.out.println("Height:" +Height);
		System.out.println("Are you student :" +is_student);
		System.out.println("Aadhar card number is:" +aadhar);
		System.out.println("teacher :" +teacher);
		System.out.println("hobby:" +hobby);
		System.out.println("readingTime:" +readingTime);
		System.out.println("cgpa:" +cgpa);
		System.out.println("siblings :" +siblings);
		
	
		
		
		
		
		
		
		
	
		
	}

}
