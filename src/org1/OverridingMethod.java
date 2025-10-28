package org1;


// to override static method static keyword should be used in all the classes for that method
class Bank{
	 double roi() {
		return 0;
	}
	
}

class ICICI extends Bank{
	 double roi() {
		return 10.5;
	}
}

class SBI extends Bank{
	 double roi() {
		return 11.4;
	}
}

public class OverridingMethod {
	public static void main(String[] args) {
		
		Bank b = new Bank();
//		System.out.println("Bank class: "+b.roi());
		
		ICICI i = new ICICI();
		System.out.println("ICICI class: "+i.roi());
		
		SBI s = new SBI();
		System.out.println("SBI class: "+s.roi());
		
	}

}
