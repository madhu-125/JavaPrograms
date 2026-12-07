package com.ExceptionHandle;

public class ExceptionTest {
	public static void main(String[] args) {

		System.out.println(0.0 / 0.0); // NaN

		System.out.println(10 / 0.0); // Infinity

		System.out.println(10.0 / 0); // Infinity

		System.out.println(-5 / 2); // -2
		System.out.println(12 / -4); // -3
		System.out.println(0 / 10); // 0

		System.out.println(10.1 / 0); // Infinity
		System.out.println(0.0 / 10); // 0.0

		try {
			System.out.println(10 / 0);
		} catch (ArithmeticException ae) {
			System.out.println("in catch A.E");
		} finally {
			System.out.println("in finally");
		}
	}
}
