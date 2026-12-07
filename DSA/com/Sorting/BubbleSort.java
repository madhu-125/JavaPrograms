package com.Sorting;

import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {
		
		int []arr = {21,12,46,8,9,2,5};
		int temp=0;
		for(int i=0;i<arr.length;i++) {
//			int min=i;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]>arr[j]) {
					arr[i]=arr[j];
				}
				temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
			}
			System.out.println(arr);
		}
		
	}
}
