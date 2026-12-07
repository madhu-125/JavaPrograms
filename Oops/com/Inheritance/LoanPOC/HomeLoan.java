package com.Inheritance.LoanPOC;

public class HomeLoan extends LoanImp {

	void homeLoanDoc() {
		System.out.println("All Your Documents received successfully !");
	}
	public static void main(String[] args) {

		System.out.println("Welcome to the Madhu Home Loan Banking !");
		
		HomeLoan h = new HomeLoan();

		if (h.getCibillScore() >= 300 && h.getCibillScore() <= 900) {
			System.out.println("Your Cibill Score Good to go lets enter remaining details ");
			if (h.getSalary() > 700000 && h.getAge() >= 25) {
				System.out.println("Good with salary & age details continue with personal details ");
				if (h.isAadharvaild() && h.isPANvaild() && h.isPhone()) {
					System.out.println("congrtulations !! your loan got approved !!");
					System.out.println("your loan Rate Of Interest is : " + h.getROI());
					h.homeLoanDoc();
				}else {
					System.out.println("Your verification details are something went worng");
				}
				
			} else {
				System.out.println("Salary is not sufficient to give Home loan !!");
			}
		} else {
			System.out.println("Your Cibil is very low so,Your not eligible for Loan");
		}
	}
}
