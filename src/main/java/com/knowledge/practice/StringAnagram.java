package com.knowledge.practice;

import java.util.Arrays;

//How do you check if two strings are anagrams?
public class StringAnagram {
    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silent";

        char[] array1 = str1.toLowerCase().toCharArray();
        char[] array2 = str2.toLowerCase().toCharArray();

        Arrays.sort(array1);
        Arrays.sort(array2);

        boolean result = Arrays.equals(array1, array2);

        if (result) {
            System.out.println("String are anagram");
        } else {
            System.out.println("String are not anagram");
        }
    }
}
