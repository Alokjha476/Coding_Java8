package com.knowledge.Top_Coding_Questions;

import java.util.HashMap;

public class TwoSumProblemsByMap {
    public static void TwoSumProblem(int[] arr, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];
            if (map.containsKey(complement)) {
                System.out.println("Indices: " + map.get(complement) + ", " + i);
            }
            map.put(arr[i], i);
        }

    }

    public static void main(String[] args) {
        int[] array = {2, 7, 11, 15, 9, 5, 7};
        int target = 9;
        TwoSumProblem(array, target);
    }
}
