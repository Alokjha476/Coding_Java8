package com.knowledge.practice;

import java.util.Arrays;

public class RightRotateByOne {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        //output 5,1,2,3,4
        int n = array.length;
        int k = 3;
        k = k % n;
        System.out.println(k);
        for (int i = 0; i < k; i++) {
            int lastIdx = array[n - 1];
            for (int j = array.length - 1; j > 0; j--) {
                array[j] = array[j - 1];

            }
            array[0] = lastIdx;

        }

        System.out.println(Arrays.toString(array));

    }
}

