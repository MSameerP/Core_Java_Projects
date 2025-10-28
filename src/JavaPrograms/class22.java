package JavaPrograms;
// constructor overloading 


public class class22 {
	 String language;

	  // constructor with no parameter
	  class22() {
	    this.language = "Java";
	  }

	  // constructor with a single parameter
	  class22(String language) {
	    this.language = language;
	  }

	  public void getName() {
	    System.out.println("Programming Langauage: " + this.language);
	  }
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		// call constructor with no parameter
	   class22 obj1 = new class22();

	    // call constructor with a single parameter
	    class22 obj2 = new class22("Python");

	    obj1.getName();
	    obj2.getName();

	}

}
