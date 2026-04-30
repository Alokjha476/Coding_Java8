package com.knowledge.string;

import java.util.Scanner;

// count the vowels and consonants in a string
public class VowelsConsonants {
    private static void findConsonantVowels(String str) {
        char[] arr = str.toCharArray();
        int vowelCount = 0, consonantsCount = 0;
        for (char ch : arr) {
            if (ch > 'a' && ch <= 'z') {
                if ("aeiou".indexOf(ch) != -1) {
                    vowelCount++;
                }
                consonantsCount++;


            }


        }
        System.out.println("Vowels count: " + vowelCount);
        System.out.println("Consonants count: " + consonantsCount);
    }

    public static void main(String[] args) {
        System.out.println("Enter the String: ");
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        findConsonantVowels(str);

    }


}
