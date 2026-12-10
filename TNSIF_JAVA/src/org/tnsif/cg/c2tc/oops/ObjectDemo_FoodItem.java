package org.tnsif.cg.c2tc.oops;

public class ObjectDemo_FoodItem {
	String name;
	double price;
	String category;
	
	void displayDetails()
	{
		System.out.println("Food Name:" +name);
		System.out.println("Price:" + price);
		System.out.println("Category:" + category);
		
		System.out.println("--------");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ObjectDemo_FoodItem item1=new ObjectDemo_FoodItem();
		item1.name="Beg Burgur";
		item1.price=129.44;
		item1.category="Fast Food";
		
		ObjectDemo_FoodItem item2=new ObjectDemo_FoodItem();
		item2.name="Paneer Pizza";
		item2.price=229.44;
		item2.category="Italian";
		
		ObjectDemo_FoodItem item3=new ObjectDemo_FoodItem();
		item3.name="Cold Coffee";
		item3.price=129.44;
		item3.category="Beverages";
		
		item1.displayDetails();
		item2.displayDetails();
		item3.displayDetails();
		
		
		
		
		
				
				

	}

}
