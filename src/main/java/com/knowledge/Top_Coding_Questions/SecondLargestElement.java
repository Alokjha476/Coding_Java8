package com.knowledge.Top_Coding_Questions;

// with O(n)
public class SecondLargestElement {
    public static int secondHighest(int[] array) {
        int firstHighest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;
        int thirdHighest = Integer.MIN_VALUE;
        for (int i = 0; i < array.length; i++) {

            if (array[i] > firstHighest) {
                secondHighest = firstHighest;
                firstHighest = array[i];

            } else if (array[i] > secondHighest && array[i] != firstHighest) {
                thirdHighest = secondHighest;
                secondHighest = array[i];
            } else if (array[i] > thirdHighest && array[i] != secondHighest) {
                thirdHighest = array[i];

            }
        }
        int maxSum = firstHighest + secondHighest;
        System.out.println("Max Sum is :" + maxSum);
        return thirdHighest;

    }

    public static void main(String[] args) {
        int[] array = {5, 6, 3, 4};
        int secondHighest = secondHighest(array);
        System.out.println(secondHighest);


    }
}
