package com.knowledge.Top_Coding_Questions;

public class FindMissingNumber {
    public static int missingNumber(int[] array, int n) {
        int total = n * (n + 1) / 2;
        int sum = 0;
        for (int num : array) {
            sum += num;
        }
        return total - sum;
    }

    public static void main(String[] args) {
        int[] array = {1, 2, 4, 5};
        int length = array.length + 1;
        int missingNo = missingNumber(array, length);
        System.out.println(missingNo);

    }
}
