package org1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Collections_Topic {
	 
	

	public static void main(String[] args) {
		
		Student s1 = new Student();
		s1.setData(121, "Sam", "IS");
		
		Student s2 = new Student();
		s2.setData(122, "Sami", "CV");
		
		Student s3 = new Student();
		s3.setData(123, "Sameer", "ME");
		// Declaration
		
	//	List myList = new ArrayList();
		ArrayList myList = new ArrayList();
	//	ArrayList<String> myList = new ArrayList<String>();
	//	ArrayList<Integer> myList = new ArrayList<Integer>();
	ArrayList<Student> myList_stu = new ArrayList<Student>(); // student is a class in which many objects are created and all those can be added in arraylist
		
		// Adding data into arrayList
		
		myList.add(100);
		myList.add("Sam");
		myList.add(null);
		myList.add("A");
		myList.add("Sam");
		myList.add(null);
		myList.add(true);
		myList.add(100);
		
		//size of ArrayList
		System.out.println("Size of ArrayList: "+myList.size());
		
		// Printing Data
		System.out.println("Printing the list: "+myList);
		
		// remove value
		myList.remove(7);
		System.out.println("Afer removing printing the list: "+myList);
		
		// Insert elements
		myList.add(5,"ABC");
		System.out.println("Afer inserting printing the list: "+myList);
		
		//modify
		myList.set(7,500);
		System.out.println("Afer modifying printing the list: "+myList);
		
		//get particular element
		System.out.println("Particular element: "+myList.get(4));
		
		// Reading all the elements from arrayList
		
		// using normal loop
		for(int i=0;i<myList.size();i++) {
			System.out.println(myList.get(i));
		}
		System.out.println("----------------------------------------------------");
		// using enhanced for loop
		for(Object x:myList) {
			System.out.println(x);
		}
		System.out.println("----------------------------------------------------");

		// using iterator
		Iterator it = myList.iterator();
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		// checking empty or not
		
		System.out.println("Is empty: "+myList.isEmpty());
		
		//clear every data
		
		myList.clear();
		System.out.println("after clearing : Is empty: "+myList.isEmpty());
		//adding the student objects to the list
		myList_stu.add(s1);
		myList_stu.add(s2);
		myList_stu.add(s3);
		
		for(int i=0;i<myList_stu.size();i++) {
			Student s = myList_stu.get(i);
			System.out.println("The data is, id: "+s.sid+", name: "+s.sname+", Dept: "+s.sdept);
		}
		
		System.out.println("-----------------------");
		
		for(Student s:myList_stu) {
			System.out.println("The data is, id: "+s.sid+", name: "+s.sname+", Dept: "+s.sdept);	
		}
		System.out.println("-----------------------");
		Iterator<Student> i = myList_stu.iterator();
		while(i.hasNext()) {
			Student s = i.next();
			System.out.println("The data is, id: "+s.sid+", name: "+s.sname+", Dept: "+s.sdept);

		}
		
		
	
}

}
