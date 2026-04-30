package com.knowledge.arrays;

import java.util.Arrays;

public class RemoveElement {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        int removed = 4;
        boolean isRemoved = false;
        int idx = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == removed) {
                continue;
            }
            array[idx++] = array[i];

        }
        for (int i = 0; i < idx; i++) {
            System.out.println(array[i]);

        }
    }
}
