package com.knowledge.Top_Coding_Questions;

public class RemoveDuplicatesInArray {
    public static void main(String[] args) {
        int[] array = {1, 2, 2, 3, 4, 4, 5};
        int n = array.length;
        int j = 0;
        for (int i = 0; i < n - 1; i++) {
            if (array[i] != array[i + 1]) {
                array[j++] = array[i];
            }
        }

        array[j++] = array[n - 1];
        for (int i = 0; i < j; i++) {
            System.out.print(array[i] + " ");

        }

    }
}
