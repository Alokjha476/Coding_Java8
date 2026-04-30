package com.knowledge.practice;

import java.util.HashMap;
import java.util.Map;

public class SortByValueMap {
    public static void main(String[] args) {
        Map<Integer,String> map = new HashMap<>();
        map.put(3,"three");
        map.put(4,"four");
        map.put(1,"one");
        map.put(2,"two");

        System.out.println("Original Map: " + map);
            map.entrySet().stream()
                    .sorted(Map.Entry.comparingByValue())
                    .forEach(entry -> System.out.println(entry.getKey() + " : " + entry.getValue()));
    }
}
