package com.knowledge.Top_Coding_Questions;

public class AllSubstring {
    public static void main(String[] args) {
        String str = "abcd";
        int n = str.length();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
            String ch = str.substring(i, j);
                System.out.println(ch);
            }
        }
    }
}
