package com.knowledge.arrays;

public class PrintDuplicates {
    public static void main(String[] args) {
        int []  arr = {1,2,2,3,3,3,7,7,7};
        int n = arr.length;
        int idx = 0;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] == arr[i + 1] && (i == 0 || arr[i] != arr[i - 1])) {// Agar hm zero idx pr hain to previous ko check mt kro
                arr[idx++] = arr[i];
            }
        }
        for (int i = 0; i < idx; i++) {
            System.out.println(arr[i]);
        }


    }
}
