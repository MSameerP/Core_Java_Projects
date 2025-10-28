package org1;

import java.util.Arrays;
import java.util.Scanner;

public class Input {
	public static void main(String[] args) {
		
		int a[] = new int[5];
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int num =  sc.nextInt();
		System.out.println("Entered number is :"+num);
		
		System.out.println("Enter the city name:");
		String cityName =  sc.next();
		System.out.println("Entered city name is :"+cityName);
		
		for(int i=0;i<a.length;i++) {
			System.out.println("Enter the value for the position "+(i+1));
			a[i]= sc.nextInt();
		}
		
		System.out.println("The given input array is "+Arrays.toString(a));
	}

}
