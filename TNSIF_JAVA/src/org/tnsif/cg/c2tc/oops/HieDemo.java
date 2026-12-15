package org.tnsif.cg.c2tc.oops;

class Company{
	String name = "cgi";
	int id = 123;
	void show(){
		System.out.println("Company name is :" + name );
		System.out.println("emp id is:" + id);
		
		
	}
	
	
}
class Manager2 extends Company{
	int takingleaves = 2;
	String Reason = "Emergence";
	void display()
	{
		System.out.println("Number of leaves approved is :" + takingleaves);
		System.out.println("Reason for leaves:" + Reason);
		
	}
	void approvestatus() {
		System.out.println("Leaves are approved ");
	}
	
	
}

class L2Manger extends Company{
	int Peningleaves = 10;
	int takingleaves = 2;
	int totalleaves = 20;
	int Remainingleaves ;
	
	void pending()
	{
		Remainingleaves = Peningleaves- takingleaves;
	}
			
	
}


public class HieDemo {

	public static void main(String[] args) {
		Manager2 manager1 = new Manager2();
		
		L2Manger empL2Manger=new L2Manger();
		
		empL2Manger.show();
		manager1.display();
		empL2Manger.pending();
		
		
		
		
		
		
		
		
		// TODO Auto-generated method stub

	}

}
