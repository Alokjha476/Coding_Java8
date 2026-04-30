package com.knowledge.Top_Coding_Questions;

public class StringPalindrome {
    public static void main(String[] args) {
        String str = "madam";
        boolean palindrome = true;
        int firstIdx = 0;
        StringBuilder sb = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            if (str.charAt(i) != str.charAt(firstIdx++)) {
                palindrome = false;
                break;

            }

        }
        if (palindrome) {
            System.out.println("String is Palindrome");
        } else {
            System.out.println("String is not Palindrome");
        }
    }
}
