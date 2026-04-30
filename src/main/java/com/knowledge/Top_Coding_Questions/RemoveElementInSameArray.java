package com.knowledge.Top_Coding_Questions;

import java.util.Arrays;

public class RemoveElementInSameArray {
    public static void main(String[] args) {
        int[] arr = {1, 5, 3, 4, 2};
        int removeElement = 3;
        int n = arr.length;
        int j = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] != removeElement) {
                arr[j] = arr[i];
                j++;
            }

        }

        for (int i = 0; i < j; i++) {
            System.out.print(arr[i] + " ");

        }
      //  System.out.println(Arrays.toString(Arrays.copyOf(arr, j)));
    }
}
