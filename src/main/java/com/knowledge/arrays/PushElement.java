package com.knowledge.arrays;

import java.util.Arrays;

// Push the element in correct position
public class PushElement {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4};
        int pushElement = 5;
        int[] newArray = new int[array.length + 1];

        boolean isPushed = false;
        int idx = 0;
        for (int i = 0; i < array.length; i++) {
            if (!isPushed && array[i] > pushElement) {
                newArray[idx++] = pushElement;
                isPushed = true;
            }
            newArray[idx++] = array[i];
        }
        if (!isPushed) {
            newArray[idx++] = pushElement;

        }
        System.out.println(Arrays.toString(newArray));

    }
}
