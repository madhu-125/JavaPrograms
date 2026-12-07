package com.Inheritance;

class Student implements Cloneable {
	int id;
	String name;
	int marks;
	Branch branch;

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}

	Student(int id, String name, int marks, Branch branch) {
		this.id = id;
		this.name = name;
		this.marks = marks;
		this.branch = branch;
	}
}

class Branch {

	String br;

	Branch(String br) {
		this.br = br;
	}

}

public class ShallowCopy1 {

	public static void main(String[] args) throws CloneNotSupportedException {

		Branch b = new Branch("CSE");
		Student s1 = new Student(1, "Madhu", 89, b);

		System.out.println("First Object");
		System.out.println(s1.id);
		System.out.println(s1.name);
		System.out.println(s1.marks);
		System.out.println(s1.branch.br);
		System.out.println("==========================");

		Student s2 = (Student) s1.clone();

		System.out.println("Second Object");
		System.out.println(s2.id);
		System.out.println(s2.name);
		System.out.println(s2.marks);
		System.out.println(s2.branch.br);
		System.out.println("==========================");

		s2.id = 2;
		s2.name = "Ashok";
		s2.marks = 90;
		s2.branch.br = "CSE-Ai/ML";

		System.out.println("Second Object");
		System.out.println(s2.id);
		System.out.println(s2.name);
		System.out.println(s2.marks);
		System.out.println(s2.branch.br);
		System.out.println("==========================");

		System.out.println("First Object");
		System.out.println(s2.id);
		System.out.println(s2.name);
		System.out.println(s2.marks);
		System.out.println(s2.branch.br);
		System.out.println("==========================");
	}

}
