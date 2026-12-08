package com.Arrays.twoPointers;

import java.util.Scanner;

public class WindowMAxSum {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int[] users = { 10, 20, 30, 40, 50, 60, 70 };

		System.out.println(" Enter the Number of Days : ");
		int days = sc.nextInt();
		int windowSum = 0;
		int avg = 0;

		for (int i = 0; i < days; i++) {
			windowSum = windowSum + users[i];
		}
		System.out.println("The users in last three days : " + windowSum);
		avg = windowSum / days;
		System.out.println("The Average of users in last three days : " + avg);
		
		for(int i=1;i<=users.length-days;i++) {
			windowSum=windowSum-users[i-1];
			windowSum=windowSum+users[i+days-1];
			System.out.println("The total overall users in last three days : " + windowSum);
		avg=windowSum/days;
		System.out.println("The Average of overall users in last three days : " + avg);
		}
	}
}
