package com.Inheritance.LoanPOC;

import java.util.Scanner;

public class PersonalLoan extends LoanImp {
	Scanner sc = new Scanner(System.in);

	void getDocInfo() {
		System.out.println("All Documents are verified !");
	}

	public static void main(String[] args) {

		System.out.println("Welcome to Madhu Personal Loan Banking"); 
		PersonalLoan p = new PersonalLoan();

		int age = p.getAge();
		double sal = p.getSalary();
		int cibill = p.getCibillScore();

		if (age > 23 && sal > 500000 && cibill <= 900 && cibill >= 300 && p.isAadharvaild() && p.isPANvaild() && p.isPhone()) {
//			p.getDocInfo();
			System.out.println("Congratulation your Eligible Loan");
			System.out.println(" Your Rate of Interest is : " + p.getROI());
		} else {
//			p.getDocInfo();
			System.out.println(" Your Not eligible for Loan, sorry better luck next time");
		}

	}
}