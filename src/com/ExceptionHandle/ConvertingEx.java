package com.ExceptionHandle;

import java.util.Scanner;

public class ConvertingEx {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a numbeer ; ");
		String a = sc.next();
		int d = Integer.parseInt(a);

		System.out.println("Enter a number : ");
		String b = sc.next();
		int c = Integer.parseInt(b);

		try {
			int result = d / c;
			System.out.println(result);
		} catch (ArithmeticException e) {
			System.out.println(e.getMessage());
		} finally {
			System.out.println("in finally method");
		}
		System.out.println("Enter arr  index number : ");
		int ae = sc.nextInt();
		int[] arr = new int[ae];

		try {
			arr[3] = 8;
		} catch (ArrayIndexOutOfBoundsException z) {
			System.out.println(z.getLocalizedMessage());
		} finally {
			System.out.println("finally 2");
		}

	}

}
