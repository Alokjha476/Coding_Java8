package com.knowledge.Top_Coding_Questions;

public class MaxSumArray {
    public static int maxSumInArray(int[] array) {
        int n = array.length;
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n ; j++) {
                if (array[i] + array[j] > maxSum) {
                    maxSum = array[i] + array[j];

                }
            }
        }
        return maxSum;
    }
    public static void main(String[] args) {
        int[] array = {1,2,3,4,5};
        int maxSum = maxSumInArray(array);
        System.out.println("Maximum sum of two elements in the array: " + maxSum);

    }
}
