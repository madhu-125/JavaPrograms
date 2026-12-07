package com.ExceptionHandle;

public class ExceptionTest1 {

	public static void main(String[] args) {

		int i = 14;
		int j = 0;

		try {
			System.out.println(" in try");
			int result = i / j;
		}
		catch(ArithmeticException ae) {
			System.out.println("in catch A.E");
		}
		finally {
			System.out.println(" in finally");
		}

		System.out.println("After Finally method Statement");
	}
}
