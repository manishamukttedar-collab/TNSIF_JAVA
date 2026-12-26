package org.tnsif.cg.c2tc.string;

public class StringBufferDemo {

	public static void main(String[] args) {
		StringBuffer buffer = new StringBuffer("start\n");
		
		Thread Thread1 = new Thread (()->{
			buffer.append("Message from thread1\n");
			
		});
		
		Thread Thread2 = new Thread (()->{
			buffer.append("Message from thread2\n");
		});
		
		Thread1.start();
		Thread2.start();
		
		try
		{
			Thread1.join();
			Thread2.join();
			
		}catch (Exception e)
		{
			System.out.println(e);
		}
		System.out.println("final string:" + buffer.toString());
		
		
		
		
		
		
				
		
	}

}
