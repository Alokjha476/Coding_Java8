package com.knowledge.sortings;

public class BubbleSort {
    private static void bubbleSort(int[] array) {

        int length = array.length;
        for (int i = 0; i < array.length-1; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }

            }

        }
        for (int num : array) {
            System.out.print(num + " ");
        }
    }

    public static void main(String[] args) {
        int[] array = {5, 2, 4, 1, 0};
        bubbleSort(array);
    }


}
