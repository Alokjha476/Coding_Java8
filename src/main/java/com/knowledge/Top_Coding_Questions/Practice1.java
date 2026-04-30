package com.knowledge.Top_Coding_Questions;

import java.util.Arrays;

// array {5,6,7}, {1,3,5} = 567+135 = 165 output {1,6,5}
public class Practice1 {
    public static void main(String[] args) {
        int[] array1 = {5, 6, 7};
        int[] array2 = {4, 6, 2};
        int n = array1.length;
        int val = 0;
        for (int i = 0; i < array1.length; i++) {
            val = val * 10 + array1[i];

        }
        int val2 = 0;
        for (int i = 0; i < array2.length; i++) {
            val2 = val2 * 10 + array2[i];

        }

        int sum = val = val2;

        System.out.println(sum);
        int[] newArray = new int[3];
        int j = 0;
        while (sum > 0) {
            int last = sum % 10;
            newArray[j] = last;
            j++;
            sum = sum / 10;

        }

        for (int i = 0; i < newArray.length; i++) {
            System.out.print(newArray[i] + " ");

        }

    }
}
