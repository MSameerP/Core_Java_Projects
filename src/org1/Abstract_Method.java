package org1;


abstract class ABC{
	
	void sample() {
		System.out.println("This is the non-abstract method...");
	}
	
	 abstract void abc();
}
public class Abstract_Method extends ABC{
	@Override
	void abc() {
		// TODO Auto-generated method stub
		System.out.println("Method overrided in the main method.........");
	}
	
	public static void main(String[] args) {
		
		Abstract_Method a1 = new Abstract_Method();
		a1.abc();
		a1.sample();
		
	}

}
