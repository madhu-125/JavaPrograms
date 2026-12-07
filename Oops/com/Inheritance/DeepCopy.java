package com.Inheritance;

class Student2 {
	int id;
	String name;
	Address2 address;

	Student2(int id, String name, Address2 address) {
		this.id = id;
		this.name = name;
		this.address = address;
	}

	Student2(Student2 s) {
		this.id = s.id;
		this.name = s.name;
		this.address = new Address2(s.address);
	}

	void studentInfo() {
		System.out.println("Student id :" + id);
		System.out.println("Student Name : " + name);
		System.out.println("Student Address : " + address.city);
		System.out.println("====================================");
	}
}

class Address2 {
	String city;

	Address2(String city) {
		this.city = city;
	}

	Address2(Address2 add) {
		this.city = add.city;
	}
}

public class DeepCopy {
	public static void main(String[] args) {

		Address2 ad = new Address2("Kurnool");
		Student2 s1 = new Student2(1, "Naveen", ad);

		s1.studentInfo();

		Student2 s2 = new Student2(s1);
		s2.studentInfo();

		s2.id = 2;
		s2.name = "Ashok";
		s2.address.city = "Binigeri";

		s2.studentInfo();
		s1.studentInfo();

	}
}