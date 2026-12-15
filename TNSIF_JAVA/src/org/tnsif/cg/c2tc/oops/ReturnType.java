package org.tnsif.cg.c2tc.oops;


class Emp{
	String name()
	{
		return ("Manisha");
	}
}
class man{
	String name()
	{
		return ("Bhuvi");
	}
}

public class ReturnType {

	public static void main(String[] args) {
		man z1 = new man();
		z1.name();
		
		System.out.println(z1.name());
		Emp a1 = new Emp();
		a1.name();
		System.out.println(a1.name());
		
		
		// TODO Auto-generated method stub

	}

}
