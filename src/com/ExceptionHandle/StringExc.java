package com.ExceptionHandle;

import java.util.Scanner;

public class StringExc {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a name :");
		String str = sc.next();

		System.out.println("Enter a Value  :");
		int a = sc.nextInt();
		System.out.println("Enter b Value");
		int b = sc.nextInt();

		int result = a / b;
		System.out.println(result);

		try {
			System.out.println(str.charAt(result));
		} catch (StringIndexOutOfBoundsException se) {
			System.out.println("in catch");
			System.out.println(se.getLocalizedMessage());  //  Index 61 out of bounds for length 5
			System.out.println("in catch1");
			System.out.println(se.getMessage());  /// Index 61 out of bounds for length 5
			System.out.println("in catch2");
			System.out.println(se.toString());  ///  java.lang.StringIndexOutOfBoundsException: Index 61 out of bounds for length 5
			System.out.println("in catch3");
			se.printStackTrace();   //  java.lang.StringIndexOutOfBoundsException: complete exception information
			System.out.println("in catch4");
			System.out.println(se.getStackTrace());  //  [Ljava.lang.StackTraceElement;@4554617c
			System.out.println("in catch5");
			System.out.println(se.initCause(se));    ///  Exception in thread "main" java.lang.IllegalArgumentException: Self-causation not permitted
//										at java.base/java.lang.Throwable.initCause(Throwable.java:492)
//										at com.ExceptionHandle.StringExc.main(StringExc.java:35)
			System.out.println("in catch6");
			System.out.println(se.getCause());   /// null
			System.out.println("in catch7");
			System.out.println(se.getClass());   /// class java.lang.StringIndexOutOfBoundsException
		} finally {
			System.out.println("in finally");
		}
	}
}
