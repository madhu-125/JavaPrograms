package Sreaching;

public class KadanesAlgorithm {
	public static void main(String[] args) {
		int[] arr = { -2, -1, -3, 4, -1, 2, 1, -5, 4 };
		System.out.println("Maximum subarray sum : " + maxSum(arr));

	}

	private static int maxSum(int[] arr) {

		int maxsum = arr[0];
		int currentsum = arr[0];

		for (int i = 1; i < arr.length; i++) {
			currentsum = Math.max(arr[i], currentsum + arr[i]);
			maxsum = Math.max(maxsum, currentsum);
		}

		return maxsum;
	}
}
