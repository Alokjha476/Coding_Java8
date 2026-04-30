package com.knowledge.Top_Coding_Questions;

import java.util.HashMap;
import java.util.Map;
// first nonrepeating
public class FindFirstNonRepeatingChar {
    public static void main(String[] args) {
        String str = "programming";
        int n = str.length();

        Map<Character, Integer> map = new HashMap<>();
        for (Character ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        System.out.println(map);

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            int value = entry.getValue();
            if (value > 1) {
                System.out.println(entry.getKey() + " =" + entry.getValue());
                break;
            }
        }
    }
}
