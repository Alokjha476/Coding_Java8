package com.knowledge.Top_Coding_Questions;

import java.util.Arrays;

public class DeleteDuplicateElements {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 4, 4, 5, 2, 2, 5,5,6,7,8,8,7};
        Arrays.sort(arr);
        int n = arr.length;
        int idx = 0;

        for (int i = 0; i < n - 1; i++) {

            if (arr[i] != arr[i + 1]) {
                arr[idx] = arr[i];
                idx++;
            }
        }
        arr[idx] = arr[n - 1];
        idx++;
        for (int j = 0; j < idx; j++) {
            System.out.print(arr[j] + " ");

        }
    }
}
