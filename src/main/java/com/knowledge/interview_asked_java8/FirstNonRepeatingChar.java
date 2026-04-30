package com.knowledge.interview_asked_java8;

import java.util.HashMap;
import java.util.Map;

public class FirstNonRepeatingChar {
    public static void main(String[] args) {
        String string = "angand";
        Map<Character, Integer> map = new HashMap<Character, Integer>();

        for (char str : string.toCharArray()) {
            map.put(str, map.getOrDefault(str, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            char key = entry.getKey();
            int value = entry.getValue();
            if (value > 1) {
                System.out.println(key);
                break;
            }
        }

    }
}
