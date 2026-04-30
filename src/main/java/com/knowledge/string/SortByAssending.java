package com.knowledge.string;


import java.util.Map;
import java.util.TreeMap;

public class SortByAssending {
    public static void main(String[] args) {
        String[] array = {"apple", "alok", "banana", "grapefruit", "kiwi", "zap"};
        Map<String, Integer> map = new TreeMap<>();
        for (int i = 0; i < array.length; i++) {
            map.put(array[i], i);
        }
        for (String str : map.keySet()) {
            System.out.println(str);
        }

    }
}
