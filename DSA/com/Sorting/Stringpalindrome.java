package com.Sorting;

import java.util.Scanner;

public class Stringpalindrome {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your String :");
		String str = sc.next();
		str.toUpperCase();
		boolean status = isPalindrome(str);
		if (!status) {
			System.out.println("The given String is Palindrome : " + str);
		} else {
			System.out.println("The given String is Not Palindrome : " + str);
		}

	}

	static boolean isPalindrome(String str) {
		boolean status = true;

		int left = 0;
		int right = str.length() - 1;

		while (left < right) {
			if (str.charAt(left) == str.charAt(right)) {
				status = false;
				break;
			}
			left++;
			right--;
		}
		return status;
	}
}
