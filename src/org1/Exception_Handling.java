package org1;

public class Exception_Handling {
	public static void main(String[] args) {
		
		String s="Sam";
		int a[] = new int[3];
		String s1 = null;
		
		try {
			//System.out.println(10/0);  // Arithmetic exception
			//a[3]=10;  // ArrayIndexOutOfBound Exception
			//int a1 = Integer.valueOf(s); // Numberformat Exception
			//System.out.println(s1.length()); // Null pointer exception
			
			System.out.println("End of the code in try block.........");
		}catch (ArithmeticException e) {
			System.out.println("Actual exeption handling: "+e);
		}catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Actual exception handling: "+e);
		}catch (NumberFormatException e) {
			System.out.println("Actual exception handling: "+e);
		}catch (NullPointerException e) {
			System.out.println("Actual exception handling: "+e);
		}catch (Exception e) {
			System.out.println("Parent exception handling: "+e);
		}
		System.out.println("End of the code....");
		
		
		
	}

}
