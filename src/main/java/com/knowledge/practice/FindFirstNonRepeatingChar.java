package com.knowledge.practice;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
// .How do you find the first non-repeated character in a string?
public class FindFirstNonRepeatingChar {
    public static void main(String[] args) {
        String str  = "Programming";

        Map<Character, Integer> map = new LinkedHashMap<>();

        for (char ch : str.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0)+1);

        }
       for (Map.Entry<Character,Integer> entry : map.entrySet()){
           int value = entry.getValue();
           char ch = entry.getKey();
           if (value > 1){
               System.out.println(entry.getKey());
               break;
           }
       }
    }
}
