package org1;


abstract class Vehicle{
	
	String msg;
	
	Vehicle(String msg) {
		this.msg=msg;
		System.out.println("Vehicle constructor...........");
	}
	
	void display() {
		System.out.println("Name is: "+msg);
	}
}

class Honda extends Vehicle{
	
	Honda(String msg){
		super(msg);
		System.out.println("Honda Constructor...........");
	}
}

public class Abstract_Constructor {
	public static void main(String[] args) {
		
		Honda h1 = new Honda("Sameer");
		h1.display();
	}
}
