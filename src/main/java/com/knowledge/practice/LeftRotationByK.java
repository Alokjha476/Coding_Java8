package com.knowledge.practice;

import java.util.Arrays;

public class LeftRotationByK {

    public static void main(String[] args) {

        int[] array = {1, 2, 3, 4, 5}; // output 2,3,4,5,1

        int k = 2;
        int n = array.length;
        k = k % n;

        for (int i = 0; i < k; i++) {
            int zeroIdx = array[0];
            for (int j = 0; j < n-1; j++) {
                array[j] = array[j + 1];

            }

            array[n - 1] = zeroIdx;
        }

        System.out.println(Arrays.toString(array));
    }
}
