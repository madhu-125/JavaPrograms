package com.ExceptionHandle;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ArithmeticEx {

	class TestA {
		void methodA() {
			System.out.println("Method A");
		}
	}

	class TestB extends TestA {
		void methodA() {
			System.out.println("Method b");
		}
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Number : ");
		

		try {
			int a = sc.nextInt();
			int b = sc.nextInt();
			System.out.println("result =" + a / b);
		} catch (ArithmeticException e) {
			System.out.println("in catch");
			System.err.println(e.getMessage());
		}

		System.out.println("Enter the Number : ");

		try {
			int c = sc.nextInt();
			System.out.println("input mismatch");
		} catch (InputMismatchException i) {
			System.err.println("input mismatch");
//			System.out.println(i.toString());
			System.err.println(i.getMessage());
		}

		System.out.println("Enetr A name : ");
		String name= sc.next();
		System.out.println("Enter a index number : ");
		int d= sc.nextInt();
		
		try {
			System.out.println("object");
			System.out.println(name.charAt(d));
			
		
		} catch(Exception m) {
		
			System.out.println(m.getMessage());
		}
		
		finally {
			System.out.println("in final method");
		}
	}
}
