package org1;

public class Wrapper_concept {
	public static void main(String[] args) {
		
		
		//Data format converter
		String s1 = "123";
		String s2="234";
		int i1=Integer.valueOf(s1);
		int i2=Integer.parseInt(s2);
		System.out.println("Adding integers: "+(i1+Integer.valueOf(s2)));
		double d1=Double.parseDouble(s2);
		String s3="trueeee";
		System.out.println("Boolean value of string: "+Boolean.parseBoolean(s3)); //If given value is other than true then it gives false as output
		
		String s = String.valueOf(i1);
		System.out.println("String concat: "+(s+String.valueOf(i2)));
		
		//variable to object format
		int i=10;
		Integer obji=i;  //autoboxing -- converting primitive data type into its object class implicitly(automatically)
		Integer obji2 = Integer.valueOf(i);  // explicit conversion.
		
		Integer a = new Integer(3);
		int oi2= a;  // unboxing -- converting object into  primitive data type implicitly(automatically)
		int oi = a.intValue(); // explicit conversion
		
		}

}
