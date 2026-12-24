package com.multiThreading;

public class Student extends Thread {
	int stid;
	String name;
	String study;

	Student(int id, String n, String b) {
		this.stid = id;
		this.name = n;
		this.study = b;
	}

	@Override
	public void run() {
		System.out.println("id " + stid + " name : " + name + "branch : " + study);
		System.out.println();
	}

	public static void main(String[] args) {
		Student s1 = new Student(1, "Madhu", "Cse");
		Student s2 = new Student(2, "YAshwanth", "inter");
		Student s3 = new Student(3, "Ashok", "Tenthclass");

		s1.start();
		s2.start();
		s3.start();

	}

}
