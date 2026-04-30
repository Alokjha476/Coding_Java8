package com.knowledge.Top_Coding_Questions;

import java.util.*;

public class PrintDuplicates {
    public static void printDuplicatesByLogic(int[] arr) {
        int n = arr.length;
        int idx = 0;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] == arr[i + 1] && (i == 0 || arr[i] != arr[i - 1])) {// Agar hm zero idx pr hain to previous ko check mt kro
                arr[idx++] = arr[i];
            }
        }
        System.out.println("Duplicate elements are: ");
        for (int j = 0; j < idx; j++) {
            System.out.print(arr[j] + " ");
        }
    }

    public static void printDuplicatesBySet(int[] arr) {
        Set<Integer> set = new HashSet<>();
        Set<Integer> seen = new HashSet<>();
        for (int num : arr) {
            if (!seen.add(num)) {
                set.add(num);
            }
        }
        System.out.println(set);
    }


    public static void printDuplicatesByMap(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : arr) {
            // find the occurrence of every number
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        System.out.println("Duplicate elements are: ");
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.print(entry.getKey() + " ");
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 2, 3, 5, 1, 6, 4, 6, 6, 6};
        Arrays.sort(arr);
        int n = arr.length;
        printDuplicatesByLogic(arr);
        //  printDuplicatesBySet(arr);
        printDuplicatesByMap(arr);

    }
}

