package com.knowledge.Top_Coding_Questions;

import java.util.Arrays;

public class FindOccurance {

    public static void main(String[] args) {
        String str = "eaabcddddeeeea";
        char[] arr = str.toCharArray();
        Arrays.sort(arr);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            int count = 1;
            while (i < arr.length - 1 && arr[i] == arr[i + 1]) {
                count++;
                i++;
            }
            sb.append(arr[i]).append(count);

        }
        System.out.println(sb.toString());


    }
}