package org1;

interface Shape{
	
	void square();  //abstract
	
	default void circle() {    // default
		System.out.println("This is the default method in interface");
	}
	
	static void rec() {
		System.out.println("This is the static method in interface");
	}
}


public class Interface_concept implements Shape{
	
	 public void square() {
		System.out.println("Square implemented.");
	}
	
	void own() {
		System.out.println("Own method......");
	}
	public static void main(String[] args) {
		
		Shape s = new Interface_concept();
		s.circle();
		s.square();
		Shape.rec();
		
		Interface_concept i = new Interface_concept();
		i.own();
		i.circle();
		i.square();
		Shape.rec();
		
	}

}
