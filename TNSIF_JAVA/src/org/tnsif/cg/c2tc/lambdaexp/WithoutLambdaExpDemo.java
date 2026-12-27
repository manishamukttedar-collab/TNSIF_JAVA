package org.tnsif.cg.c2tc.lambdaexp;

interface Drawable
{
	public void draw();
}

class Test implements Drawable
{
	int width =10;

	@Override
	public void draw() {
		System.out.println("Draw a width:" +width);
		
	}
	
}

public class WithoutLambdaExpDemo {

	public static void main(String[] args) {
		Test t1 = new Test();
		t1.draw();

	}

}
