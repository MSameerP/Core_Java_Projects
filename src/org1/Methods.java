package org1;

public class Methods {
	
	public void m1() {
		System.out.println("No return and no parameter");
	}
	
	void m2(String name) {
		System.out.println("no parameter and returning name: "+name);
	}
	
	protected String m3() {
		return "Hello!This is returning string and no param";
	}
	
	String m4(String name) {
		return "Name is: "+name;
	}
	public static void main(String[] args) {
		
		Methods o1=new Methods();
		o1.m1();
		o1.m2("Sam");
		String s1 = o1.m3();
		String s2= o1.m4("Sam");
		System.out.println(s1+": :"+s2);
		
	}

}
