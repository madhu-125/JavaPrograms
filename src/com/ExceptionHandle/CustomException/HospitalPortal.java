package com.ExceptionHandle.CustomException;

import java.util.Scanner;

public class HospitalPortal {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Patient id : ");
		int patient_id = sc.nextInt();
		sc.nextLine();
		
		
		

		System.out.println(patient_id);
		try {
			if (patient_id > 0) {
				System.out.println("Your Enter patient_id is : " + patient_id);
			} else {
				throw new InvalidPatientException("Your Enter patient_id is invalid : " + patient_id);
			}
		}

		catch (InvalidPatientException e) {
			e.printStackTrace();
			
		}
		

		System.out.println("-------------------------------------------");
		System.out.println();
		System.out.println("Enter the Reason for sickness :");

		String reason = sc.nextLine();

		try {
			if (!reason.trim().isEmpty()) {
				System.out.println("Your enter the Reason : " + reason);
			} else {
				throw new InvalidReasonException("Reason cannot be empty");
			}
		} catch (InvalidReasonException ir) {
			ir.printStackTrace();
		}

		System.out.println("-------------------------------------------");
		System.out.println();

		System.out.println("Pay your Fess : ");
		int amount = sc.nextInt();

		try {
			if (amount > 0) {
				System.out.println("Your enter the amount : " + amount);
			} else {
				throw new InvalidAmountException("Enter the amount is invalid : " + amount);
			}
		} catch (InvalidAmountException ia) {
			ia.printStackTrace();
		}
	}

}
