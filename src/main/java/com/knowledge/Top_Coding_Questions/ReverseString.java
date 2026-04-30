package com.knowledge.Top_Coding_Questions;

public class ReverseString {
    public static void main(String[] args) {
        String str = "Programming";
        StringBuilder reversedStr = new StringBuilder();
        for (int i = str.length() - 1; i > 0; i--) {
            reversedStr.append(str.charAt(i));
        }
        System.out.println(reversedStr.toString());
    }
}
