package org2;
import org1.*;


public class General extends Methods {
	public static void main(String[] args) {
		
	
/*	Student s1=new Student();
		s1.setSid(121);
		s1.setSname("Sam");
		s1.setSdept("Mech");
		s1.display(); */
		
		Methods m1 = new Methods();
		m1.m1();  //public methods can be accessed everywhere
		
		
		General g1 = new General();
		g1.m1();
		g1.m3();  // protected method can be accessed in 
		//other packages only through inheritance and only in the child class reference variable. 
		
		
		
	}

}
