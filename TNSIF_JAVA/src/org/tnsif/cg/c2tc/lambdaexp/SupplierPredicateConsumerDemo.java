package org.tnsif.cg.c2tc.lambdaexp;


import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class SupplierPredicateConsumerDemo {
	
	

	public static void main(String[] args) {
		
		Supplier<String> bookingId=()->"Mov12345"; 
		
		
		Predicate<Integer> checkAge=age->age>=18;
		
		Consumer<String> confirmation=id->System.out.println("Booking confirmed: "+id);
		
		int age=20;
		System.out.println("BOoking id:" + bookingId.get());
		
		if(checkAge.test(age))
		{
			confirmation.accept(bookingId.get());
			
		}
		else
		{
			System.out.println("Booking not allowed");
		}
			
			
			
		
		
		
		
		
		// TODO Auto-generated method stub

	}

}
