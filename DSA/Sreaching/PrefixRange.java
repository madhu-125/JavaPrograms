package Sreaching;

import java.util.Arrays;
import java.util.Scanner;

public class PrefixRange {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int[] arr = { 2, 4, 6, 8, 10, 12, 14, 16, 18, 20 };
		int[] prefix = new int[arr.length];
		System.out.println("Before prefix values : " + Arrays.toString(arr));

		prefix[0] = arr[0];

		for (int i = 1; i < arr.length; i++) {
			prefix[i] = prefix[i - 1] + arr[i];
		}
		System.out.println("After Prefix values : " + Arrays.toString(prefix));

		System.out.println("Enter the left-side value : ");
		int l = sc.nextInt();
		System.out.println("Enter the Right-side value : ");
		int r = sc.nextInt();

		int sum = 0;

		if (l == 0) {
			sum = prefix[r];
		} else {
			sum = prefix[r] - prefix[l - 1];
		}
		System.out.println("Prefix Range value : " + sum);
	}

}
