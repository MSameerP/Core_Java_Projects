package org1;

public class Student {
	
	int sid;
	String sname;
	String sdept;
	
	// display values
	public void display() {
		System.out.println(getSid()+" "+sname+" "+sdept);
	}
	
	//object instantiation through method
	
	void setData(int id,String name,String dept) {
		sid=id;
		sname=name;
		sdept=dept;
	}

	// constructor
/*	public Student(int id,String name,String dept) {
		// TODO Auto-generated constructor stub
		sid=id;
		sname=name;
		sdept=dept;
	} */
	
	
	// getter and setter methods
	public String getSname() {
		return sname;
	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	public String getSdept() {
		return sdept;
	}

	public void setSdept(String sdept) {
		this.sdept = sdept;
	}

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

}
