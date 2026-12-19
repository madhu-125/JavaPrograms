package com.Arrays;

import java.util.Arrays;

public class IncludingArraygeRange {

    public static void main(String[] args) {

        int[][] arr = {
            {1, 3},
            {2, 5},
            {1, 9},
            {5, 6}
        };

        System.out.println(Arrays.deepToString(arr));

        for (int i = 0; i < arr.length; i++) {

            int start = arr[i][0];
            int end = arr[i][1];

            if (end - start <= 3) {
                System.out.println(Arrays.toString(arr[i]) + " = 1");
            } else {
                System.out.println(Arrays.toString(arr[i]) + " = 0");
            }
        }
    }
}