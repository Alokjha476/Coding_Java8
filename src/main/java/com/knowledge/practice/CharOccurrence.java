package com.knowledge.practice;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class CharOccurrence {
    public static void main(String[] args) {
        String str = "Programming";


        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            int count = 1;
            while (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
                i++;

            }
            stringBuilder.append(str.charAt(i)).append(count);
        }
        System.out.println(stringBuilder.toString());

    }
}
