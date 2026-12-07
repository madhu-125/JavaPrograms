package Sreaching;

import java.util.Scanner;

public class LinearSreach {

	public static void main(String[] args) {

		int[] arr = { 2, 4, 6, 1, 2, 90, 65, 23, 43, 12, 65, 35, 38, 90, 98, 73, 56, 9, 12, 43, 21, 45 };

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the key value :");

		int key = sc.nextInt();

		boolean status = false;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == key) {
				System.out.println("the Index of elements : " + i);
				status = true;
				break;
			}
		}
		if (!status) {
			System.out.println("The key value is not Found ");
		}
	}
}