package org1;

import java.util.Arrays;

public class Arrays1 {
	
	
	static int min(int arr[]) {

		int min = arr[0];

		for (int i = 0; i < arr.length; i++) {

			if (min > arr[i]) {
				min = arr[i];
			}
		}

		return min;
	}
	
	static int[] array() {
		
		return new int[] {45,78,55,66};
	}
	
	public static void main(String[] args) {
		
		int a[] = new int[5];
		a[0] = 12;
		a[1]=6;
		a[2]=3;
		a[3]=9;
		a[4]=2;
		
		int b[] = {3,1,6,5,4,2};
		
		System.out.println();
		
		System.out.println(a.length+" "+b.length+" "+a[2]);
		
		for(int i=0;i<b.length;i++) {
			System.out.println(b[i]);
		}
		System.out.println("--------------------");
		
		for(int x:b) {
			System.out.println(x);
		}
		
		System.out.println("--------------------");

		
		int c[][]= {{1,2,3},{1,2,3}};
		
		for(int arr[]:c) {
			for(int x:arr) {
				System.out.print(x+" ");
			}
			System.out.println();
			
		}
		
		System.out.println("Printing array in the form of set "+ Arrays.toString(b));
		Arrays.sort(b);
		System.out.println("After sorting "+Arrays.toString(b));
		
		
		System.out.println("Minimum number from this array is "+min(a));
		System.out.println("Returning array in the form of set "+Arrays.toString(array()));
	} 

}
