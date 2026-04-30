package com.knowledge.Top_Coding_Questions;

import java.util.Scanner;

// String m same character counts as an anagram of string n if the frequency of each character in both strings is the same.
// For example, "listen" and "silent" are anagrams of each other because they contain the same characters with the same frequency.
public class AnagramString {
    private static boolean areAnagrams(String str1, String str2) {
        if (str1.length() != str2.length()) return false;
        int[] charCount = new int[256];
        for (int i = 0; i < str1.length(); i++) {

            charCount[str1.charAt(i)]++;
            charCount[str2.charAt(i)]--;
        }
        for (int count : charCount) {
            if (count != 0) return false;

        }
        return true;
    }
    public static void main(String[] args) {
        String str1 = "ONE";
        String str2 = "ENO";
        boolean result = areAnagrams(str1, str2);
        if (result) {
            System.out.println(str1 + " and " + str2 + " are anagrams.");
        } else {
            System.out.println(str1 + " and " + str2 + " are not anagrams.");
        }
    }




}
