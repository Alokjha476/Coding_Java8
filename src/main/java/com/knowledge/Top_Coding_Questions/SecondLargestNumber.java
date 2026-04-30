package com.knowledge.Top_Coding_Questions;

public class SecondLargestNumber {
    public static void main(String[] args) {
        int[] array = {12, 35, 1, 10, 34, 1};
        int firstLargest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        int thirdLargest = Integer.MIN_VALUE;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > firstLargest) {
                thirdLargest = secondLargest;
                secondLargest = firstLargest;
                firstLargest = array[i];
            } else if (array[i] > secondLargest && array[i] != firstLargest) {
                thirdLargest = secondLargest;
                secondLargest = array[i];
            } else if (array[i] > thirdLargest && array[i] != secondLargest) {
                thirdLargest = array[i];

            }

        }
        System.out.println("First largest number :" + firstLargest);
        System.out.println("Second largest number :" + secondLargest);
        System.out.println("Third largest number :" + thirdLargest);
    }
}
