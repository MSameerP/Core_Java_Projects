package org1;

import java.util.Arrays;

public class Arrays2 {
	
	static int[] reverseArray(int arr[]) {
		
		int size =arr.length;
		
		int temp[]= new int[size];
		int index=0;
		
		for(int i=size-1;i>=0;i--) {
			temp[i]= arr[index];
			index=index+1;
		}
		return temp;
	}
	
	public static void main(String[] args) {
		
		int arr[]= {1,2,3,4,5,6,7,8,9};
		
		int rev[] = reverseArray(arr);
		System.out.println("Array before reverse: "+Arrays.toString(arr));
		System.out.println("Array after reverse: "+Arrays.toString(rev));

	}

}
