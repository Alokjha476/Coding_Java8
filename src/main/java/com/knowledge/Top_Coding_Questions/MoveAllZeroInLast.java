package com.knowledge.Top_Coding_Questions;

public class MoveAllZeroInLast {
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};
        int n = arr.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                arr[count] = arr[i];
                count++;
            }
        }
        for (int i = count; i < n; i++) {
            arr[i] = 0;
        }
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
