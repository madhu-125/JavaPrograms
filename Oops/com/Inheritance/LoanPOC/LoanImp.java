package com.Inheritance.LoanPOC;

import java.util.Scanner;

public class LoanImp implements Loan {
	Scanner sc = new Scanner(System.in);

	public boolean isAadharvaild() {
		boolean isvaild = false;
		System.out.println("Enter your Addhar card Number :");
		String aadhar = sc.next();

		isvaild = aadhar.matches("[2-9]{1}[0-9]{11}");
		return isvaild;
	}

	public boolean isPANvaild() {
		boolean isvaild = false;
		System.out.println("Enter your PAN card Number");
		String pan = sc.next();

		isvaild = pan.matches("[A-Z/a-z]{5}[0-9]{4}[A-Z/a-z]{1}");
		return isvaild;
	}

	public boolean isPhone() {
		boolean isvaild = false;
		System.out.println("Enter your Phone Number :");
		String phone = sc.next();

		isvaild = phone.matches("[6-9]{1}[0-9]{9}");
		return isvaild;
	}

	public double getROI() {
		double roi = 20.0;
		int cibill = getCibillScore();

		if (cibill > 900 || cibill < 300) {
			System.out.println("your Cibill Score is Invaild");
		} else if (cibill >= 800 && cibill <= 900) {
			System.out.println("Your Credit profile ,best loan terms..-Excellent");
			roi = roi - 11.0;
		} else if (cibill > 770 && cibill < 800) {
			System.out.println("High approval Chances, comptitive reates. - very good");
			roi = roi - 9.0;
		} else if (cibill >= 700 && cibill <= 770) {
			System.out.println(" Eligible for most loans with decet terms. -good");
			roi = roi - 8.0;
		} else if (cibill > 700 && cibill <= 600) {
			System.out.println("May loans but at higher interest ... Average");
			roi = roi - 7.0;
		} else {
			System.out.println("High risk; loan application often rejected. + poor");
		}

		return roi;
	}

	public int getCibillScore() {
		System.out.println("Enter your Cibill Score");
		int cibill = sc.nextInt();
		return cibill;
	}

	public int getAge() {
		System.out.println("Enter your Age :");
		int age = sc.nextInt();
		return age;
	}

	public double getSalary() {
		System.out.println("Enter Your salary");
		double salary = sc.nextDouble();
		return salary;
	}

}
