package com.knowledge.Top_Coding_Questions;

import java.util.Arrays;

public class RotateArray {
    public static void rightRotatedArray(int[] arr, int k) {
        int n = arr.length;
        k = k % n;

        for (int i = 0; i < k; i++) {
            int last = arr[n - 1];
            for (int j = n - 1; j > 0; j--) {
                arr[j] = arr[j - 1];
            }
            arr[0] = last;
            System.out.println(Arrays.toString(arr));
        }

    }

    public static void leftRotate(int[] array, int k) {
        int n = array.length;
        k = k % n;
        for (int i = 0; i < k; i++) {
            int firstIdx = array[0];

            for (int j = 0; j < n - 1; j++) {
                array[j] = array[j + 1];

            }
            array[n - 1] = firstIdx;
        }

        System.out.println(Arrays.toString(array));

    }

    public static void main(String[] args) {
        int[] array = {1,2,3,4,5};
        int[] array1 = {1,2,3,4,5};
        int rightRotatePosition = 2;
        rightRotatedArray(array, rightRotatePosition);
        leftRotate(array1, rightRotatePosition);
    }
}
