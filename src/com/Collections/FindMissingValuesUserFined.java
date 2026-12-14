package com.Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class FindMissingValuesUserFined {
	public static void main(String[] args) {

		List<Integer> lis = new ArrayList<>();

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the List length : ");
		int len = sc.nextInt();
		int j;

		for (j = 0; j < len; j++) {

		}

		System.out.println("Enter the List elements : ");
		for (int i = 0; i < j; i++) {
			Integer value = sc.nextInt();
			lis.add(value);

		}

		System.out.println(lis);

		int max = Collections.max(lis);
		int min = Collections.min(lis);

		for (int i = min; i < max; i++) {
			if (!lis.contains(i)) {
				System.out.println(i);
			}
		}
		sc.close();
	}

}
