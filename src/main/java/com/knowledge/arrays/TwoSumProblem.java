package com.knowledge.arrays;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

//Find Pair with Given Sum
public class TwoSumProblem {
    public static void findTwoSumBySet(int target, int[] array) {
        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < array.length; i++) {
            int diff = target - array[i];
            if (set.contains(diff)) {
                System.out.println(diff + " " + array[i]);
            }
            set.add(array[i]);
        }

    }
    private static void findTwoSumByMap(int target, int[] array) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < array.length; i++) {

            int diff = target - array[i];
            if (map.containsKey(diff)) {
                System.out.println(diff + " " + i);
            }
            map.put(array[i], i);
            System.out.println(map);
        }

    }

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6};
        int target = 6;
        //findTwoSumBySet(target, array);
        findTwoSumByMap(target, array);


    }




}
