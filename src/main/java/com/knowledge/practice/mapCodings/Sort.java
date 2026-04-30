package com.knowledge.practice.mapCodings;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

//  sort by value in map and key in map
public class Sort {
    public static void main(String[] args) {
        Map<Integer, String> map = new LinkedHashMap<>();
        map.put(1, "A");
        map.put(2, "e");
        map.put(4, "h");
        map.put(3, "g");
        map.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach(System.out::println);
        System.out.println("-----------------------------");
        map.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(System.out::println);
    }
}
