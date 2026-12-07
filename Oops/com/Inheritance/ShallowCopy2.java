package com.Inheritance;

class Student1 {
	int id;
	String name;
	Address1 add;

	Student1(int id, String name, Address1 add) {
		this.id = id;
		this.name = name;
		this.add = add;
	}

	Student1(Student1 stud) {
		this.id = stud.id;
		this.name = stud.name;
		this.add = stud.add;

	}

	void studentInfo() {
		System.out.println("Student Id : " + id);
		System.out.println("Student Name : " + name);
		System.out.println("Student Address : " + add.city);
		System.out.println("================================");
	}

}

class Address1 {
	String city;

	Address1(String city) {
		this.city = city;
	}
}

public class ShallowCopy2 {

	public static void main(String[] args) {

		Address1 ad = new Address1("Kurnool");
		Student1 s1 = new Student1(1, "Madhu", ad);

		s1.studentInfo();

		Student1 s2 = new Student1(s1);
		s2.studentInfo();
		s2.id = 2;
		s2.name = "Yashwanth";
		s2.add.city = "Rampuram";
		s2.studentInfo();
		s1.studentInfo();

	}

}
