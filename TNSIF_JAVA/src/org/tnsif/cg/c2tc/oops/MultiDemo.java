package org.tnsif.cg.c2tc.oops;

class Triangle{
	void show(int sides,String color)
	{
		
		System.out.println("Color of the triangle:" + color);
		System.out.println("size of the triangle:" +sides);
	}
}
class circle extends Triangle{
	void display(float diameter,String color)
	{
		System.out.println("color of circle is :" +color);
		System.out.println("size of the circle is:" +diameter);
		
	}
}
class rectangle extends circle{
	void out(int sides,String color)
	{
		System.out.println("color of the rectangle:"+ color);
		System.out.println("size of the rectangle is:" +sides);
	}
	
}




public class MultiDemo {

	public static void main(String[] args) {
		Triangle t1=new Triangle();
		t1.show(3, "Green");
		circle c1 = new circle();
		c1.display(0, "Blue");
		rectangle r1=new rectangle();
		r1.out(4, "yellow");
		
		
		
		
		
		
		
		
		
		

	}

}
