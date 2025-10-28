package JavaPrograms;
// constructors with parameter passing 
public class class20 {
	
	String languages;

	  // constructor accepting single value
	  class20(String lang) {
	    languages = lang;
	    System.out.println(languages + " Programming Language");
	  }
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// call constructor by passing a single value
	    class20 obj1 = new class20("Java");
	    class20 obj2 = new class20("Python");
	    class20 obj3 = new class20("C++");
		
		
	}

}
