package com.knowledge.Top_Coding_Questions;

import java.util.HashMap;
import java.util.Map;

public class PrintDuplicatesInString {

    public static void main(String[] args) {
        String str = "programming";

        char[] charArray = str.toCharArray();

        Map<Character, Integer> map = new HashMap<>();
        for (char ch : charArray) {
            map.put(ch, map.getOrDefault(ch,0)+1);

        }
        for(Map.Entry<Character, Integer> entry : map.entrySet()){
            if (entry.getValue()>1){
                System.out.print(entry.getKey() + " " );
            }
        }

    }
}
