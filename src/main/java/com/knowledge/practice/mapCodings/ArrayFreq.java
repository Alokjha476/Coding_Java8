package com.knowledge.practice.mapCodings;

import java.util.LinkedHashMap;
import java.util.Map;

public class ArrayFreq {
    public static void main(String[] args) {
        int[] array = {1, 2, 2, 2, 3, 4, 4, 4};

        Map<Integer, Integer> map = new LinkedHashMap<>();
        for (int num : array) {
            map.put(num, map.getOrDefault(num, 0) + 1);

        }
        System.out.println(map);

        map.entrySet().stream().filter(entry -> entry.getValue() > 1).forEach(entry -> System.out.println(entry.getKey()));

    }
}
