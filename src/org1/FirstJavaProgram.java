package org1;

public class FirstJavaProgram {
	public static void main(String[] args) {
		
		int a;
		a=10;
		int b=12;
		
		System.out.println("Welcome to JAVA");
		System.out.println(10+20);
		System.out.println("This is just used for testing"+" "+(a+b));
		
		int c=0;
		while(c<10) {
			if(c==5) {
				break;
			}
			System.out.println(c);
			c++;
		}
		System.out.println("-----------------------");
		
		int d=0;
		do {
			if(d==5) {
				break;
			}
			System.out.println(d);
			d++;
			
		}while(d<10);
		System.out.println("-----------------------");

		for(int e=0;e<10;e++) {
			if(e==5) {
				break;
			}
			System.out.println(e);
		}
		System.out.println("-----------------------");

		
	} 
}
