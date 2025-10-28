package org1;

public class StudentMain {
	public static void main(String[] args) {
		
		//object instantiation through object variable or reference variable
		Student s1 = new Student();
		s1.setSid(122);
		s1.sname="Sami";
		s1.sdept="IS";
		s1.display();
		
		//object instantiation through method
		
		Student s2 = new Student();
		s2.setData(123, "Sam", "CS");
		s2.display();  
		
		Student s3 = new Student();
		s3.setData(123, "Sameer", "ME");
		
		//object instantiation through constructor
	//	Student s3 = new Student(124, "Sameer", "Ae");
	//	s3.display();
		
	//	new Student().display();
	//	Student s4 = new Student(),s5=new Student();
	//	s4.display();s5.display();
		
	}

}
