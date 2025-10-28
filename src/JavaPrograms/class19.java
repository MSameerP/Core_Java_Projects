package JavaPrograms;
 // Constructor with no arguments declaration 

	  public class class19 {
	int i;

	  // constructor with no parameter
	  class19() {
	    i = 5;
	    System.out.println("Constructor is called");
	  }

	 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		 // calling the constructor without any parameter
	    class19 obj = new class19();
	    System.out.println("Value of i: " + obj.i);
	}

}
