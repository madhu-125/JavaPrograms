package com.ExceptionHandle.CustomException;

import java.util.Scanner;

public class VechileRegistration {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Your age ");
		int age = sc.nextInt();
		try {
			if (age >= 18) {
				System.out.println("your entered age : " + age);
			} else {
				throw new InvalidAgeForRegistrationException("Your age is invalid ");

			}

		} catch (InvalidAgeForRegistrationException ae) {
			ae.printStackTrace();
		}

		System.out.println("Enter Your Divering License :");
		String LicenseNum = sc.next();

		try {
			if (LicenseNum.length() >= 8 && LicenseNum.length() <= 15) {
				System.out.println("Your Divering License : " + LicenseNum);
			} else {
				throw new InvalidLicenseNumberException("Your Divering License is invalid ");
			}

		} catch (InvalidLicenseNumberException le) {
			le.printStackTrace();
		}

		System.out.println("Your License test status : ");
		boolean status = sc.nextBoolean();

		try {

			if (status ==true) {
				System.out.println("Your License test status is " + status);
			} else {
				throw new DrivingTestNOtQualifieldException("Your License test NOt Qualifield");
			}

		} catch (DrivingTestNOtQualifieldException de) {
			de.printStackTrace();
		}

		System.out.println("Pay your payment :");
		double amount = sc.nextDouble();

		try {
			if (amount >= 1500) {
				System.out.println("ok , complement your payment : " + amount);
			} else {
				throw new InsufficentAmountException(" Your balance is Insufficent ");
			}

		} catch (InsufficentAmountException ia) {
			ia.printStackTrace();
		}

	}

}

class InvalidLicenseNumberException extends Exception {
	InvalidLicenseNumberException(String msg) {
		super(msg);
	}
}

class InvalidAgeForRegistrationException extends Exception {
	InvalidAgeForRegistrationException(String msg) {
		super(msg);
	}
}

class DrivingTestNOtQualifieldException extends Exception {
	DrivingTestNOtQualifieldException(String msg) {
		super(msg);
	}
}


class InsufficentAmountException extends Exception {
	InsufficentAmountException(String msg) {
		super(msg);
	}
}
