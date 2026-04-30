package com.knowledge.string;

public class FindVowelAndConst {
    public static void main(String[] args) {
        String word = "programming";
        int constant = 0;
        int vowels= 0;
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowels++;
            }
            constant++;
        }
        System.out.println("Vowels are = " + vowels + " :" + "Constant are = " + constant);
    }
}
