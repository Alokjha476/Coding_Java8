package com.knowledge.Top_Coding_Questions;

import java.util.HashMap;
import java.util.Map;

public class FirstLastOccurrence {
    public static void main(String[] args) {
        String str = "Programming";

        int findIdx = str.indexOf('g', 3);
        System.out.println(findIdx);

        int findLastIdx = str.lastIndexOf('g');
        System.out.println(findLastIdx);

        Map<Character, Integer> map = new HashMap<>();
        for(Character ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        System.out.println(map);

        String string = "15215232";

        for(Character ch : string.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        System.out.println(map);
    }
}
