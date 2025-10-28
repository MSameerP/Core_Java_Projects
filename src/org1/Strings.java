package org1;

import java.util.Arrays;

public class Strings {
	public static void main(String[] args) {
		
		String s1 = "Welcome";
		String s2 = "to JAVA";
		String s3 = "abcd@gmail.com sam";
		String s4 = "$12,963,248";
		String snew = new String("Welcome");		
		System.out.println("Length of the string is: "+s1.length());
		System.out.println("Concatination: "+s1.concat(s2));
		System.out.println(s1.concat("to JAVA"));
		System.out.println(s1.concat(" ").concat(s2));
		System.out.println("Upper case: "+s1.toUpperCase());
		System.out.println("Lower case: "+s1.toLowerCase());
		System.out.println("Substring: "+s1.substring(0, 5));
		System.out.println("Substring: "+s1.substring(5));
		System.out.println("------------");
		String arr[] = s3.split("@");
		System.out.println(arr[0]+" "+arr[1]);
		System.out.println("Split: "+Arrays.toString(arr));
		String arr1[] = s3.split(" ");
		System.out.println(arr1[0]+" "+arr1[1]);
		System.out.println("Split: "+Arrays.toString(arr1));
		System.out.println("-----------------------");
		System.out.println("Replace: "+ s4.replace("$", "").replace(",",""));
		System.out.println("Contains: "+s1.contains("elc"));
		System.out.println("New string is: "+snew);
		System.out.println("Equals method: "+s1.equals(snew));
		System.out.println("== method: "+(s1==snew));
		System.out.println("Char at: "+s1.charAt(3));
		
		StringBuffer sb1 = new StringBuffer("Welcome to the party");
		System.out.println("Before reversing the string by string buffer: "+sb1);
		sb1.reverse();
		System.out.println("After reversing the string by string buffer: "+sb1);
		sb1.reverse();
		sb1.append(" ").append("But be carefull");
		System.out.println(sb1);
		StringBuilder sb2 = new StringBuilder("Hello");
		
		
		
	}

}
