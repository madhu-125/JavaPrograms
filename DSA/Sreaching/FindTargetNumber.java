package Sreaching;

import java.util.Arrays;
import java.util.Scanner;

public class FindTargetNumber {

	static void targetvalue(int[] arr, int target) {

		int left = 0;
		int right = arr.length - 1;

		while (left < right) {
			int sum = arr[left] + arr[right];
			if (sum == target) {
				System.out.println(arr[left] + "---->" + left + " " + arr[right] + "----->" + right);
				System.out.println("your target value is found");
				break;
			} else if (sum > target) {
				System.out.println("sum value : " + sum);
			} else {
				System.out.println("NOt Found");
			}
		}

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int[] arr = { 1, 3, 5, 6, 8, 32, 51, 24, 56, 89, 12, 11, 9, 61 };
		System.out.println(Arrays.toString(arr));

		System.out.println("Enter the Target value");
		int target = sc.nextInt();

		targetvalue(arr, target);

	}

}
