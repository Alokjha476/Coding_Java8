package com.knowledge.arrays;

public class MaxSumOfGivenNumber {
    public static void main(String[] args) {
        int[] array = {1, 2, 35, -6, -8, 10};
        int target = 16;

        int maxSum = Integer.MIN_VALUE;
        int currentSum = 0;
        for (int num : array) {
            currentSum += num;

            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
            if (currentSum < 0) {
                currentSum = 0;
            }
        }

        System.out.println(maxSum);

    }
}
