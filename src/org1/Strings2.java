package org1;

public class Strings2 {
	public static void main(String[] args) {
		
		String s1 = "Manoj";
		String s2 = "Manilla";
		String s3 ="Java is a programming language. Java is a platform. Java is an Island.";
		String s4= "Sameer123456Java";
		
		
		System.out.println("Concat by using join: "+String.join(" ",s1,s2));
		System.out.println(s1.substring(1));
		
		System.out.println(s3.replace("Java", "kava"));
		System.out.println(s3.replaceFirst("Java","Kava"));
		System.out.println("ReplaceAll with regex: "+s4.replaceAll("[1-9]", "p")); //considered [1-9] as a regex and replaces each digit with letter p from replace all.
		System.out.println(s4.replace("[1-9]", "p"));
		
		System.out.println(s4.replace("123", "p"));
		System.out.println("ReplaceAll with regex: "+s4.replaceAll("[1-9]{6}", "p"));
		
		
		
	}

}
