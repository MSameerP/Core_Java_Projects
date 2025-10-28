package org1;

class Animal{
	String color="White";
	
	void eat() {
		System.out.println("Eating....");
	}
}

class Dog extends Animal{
	String color="Black";
	
	void display() {
		System.out.println("Color is: "+super.color);
	}
	
	void eat() {
		System.out.println("Dog eating......");
		super.eat();
	}
}
public class Super_keyword {
	public static void main(String[] args) {
		
		Dog d = new Dog();
		d.display();
		d.eat();
	}

}
