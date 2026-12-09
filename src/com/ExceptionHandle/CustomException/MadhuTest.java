package com.ExceptionHandle.CustomException;

import java.util.*;

public class MadhuTest {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age :");
		int age = sc.nextInt();

//		if(age >= 18) {
//			System.out.println("Your Eligible for Voting and Driving");
//		}
//		else {
//			throw new MadhuException("no Eligible to vote");
//		}

		try {
			if (age >= 18) {
				System.out.println("Your Eligible for Voting and Driving");
			} else {
				throw new MadhuException(" your not eligible for voting");
			}
		}

		catch (MadhuException e) {
			e.printStackTrace();
		}

		System.out.println("check check check!!!!! ");
	}
}


class MadhuException extends Exception {

	MadhuException(String msg) {

		super(msg);
	}
}