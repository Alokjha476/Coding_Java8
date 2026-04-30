package com.knowledge.arrays;

public class MaxSum {
    public static void main(String[] args) {
        int [] array = {1,2,3,-1,0,-9,5,9};
        int maxSum = array[0];
        int currentSum = 0;
        for (int num : array) {
            currentSum += num;
            if (currentSum > maxSum) {
                maxSum = currentSum;
            }
// In Kadane Algorithm neglect the negetive value and reset it
            if (currentSum < 0){
                currentSum = 0;
            }
        }

        System.out.println(maxSum);
    }
}
