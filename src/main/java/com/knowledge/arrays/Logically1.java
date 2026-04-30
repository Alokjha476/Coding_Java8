package com.knowledge.arrays;

import java.util.HashMap;
import java.util.Map;

//Print Only Elements That Appear Exactly Twice
public class Logically1 {
    public static void usingByMap(int[] array) {
        Map<Integer, Integer> map = new HashMap<>();
        int duplicates = 0;

        for (int num : array) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        System.out.println(map);
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int value = entry.getValue();
            int key = entry.getKey();
            if (value == 2) {
                System.out.print(entry.getKey() + " ");
            }
        }

    }

    public static void main(String[] args) {
        int[] array = {1, 2, 2, 3, 4, 4, 5, 5, 6, 7, 8, 9, 9};
        usingByMap(array);

    }
}
