package com.knowledge.string;

import java.util.HashSet;

// remove duplicate char from string
public class RemoveDuplicateChar {
    public static void main(String[] args) {
        String str = "programming";
        char[] charArray = str.toCharArray();
        HashSet<Character> set = new HashSet<>();
        StringBuilder sb = new StringBuilder();
        for (char ch : charArray) {
            if (!set.contains(ch)) {
                set.add(ch);
                sb.append(ch);

            }
        }
        System.out.println( sb.toString().trim());


    }
}
