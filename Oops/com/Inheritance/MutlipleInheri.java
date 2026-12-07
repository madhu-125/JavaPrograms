package com.Inheritance;

interface A {

	default void display() {
		System.out.println("Method A");
	}
}

interface B {
	default void display() {
		System.out.println("Method B");
	}
}

class MutlipleInheri implements A, B {

	public static void main(String[] args) {

		MutlipleInheri m = new MutlipleInheri();
		m.display();
	}

	public void display() {
		A.super.display();
		B.super.display();

		System.out.println("MutlipleInheri method");
	}

}
