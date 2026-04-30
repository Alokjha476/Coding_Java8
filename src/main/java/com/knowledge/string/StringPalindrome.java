package com.knowledge.string;

public class StringPalindrome {
    public static void main(String[] args) {
        String str = "madam";
        boolean notPal = false;
        for (int i = str.length() - 1; i >= 0; i--) {
            if (str.charAt(i) != str.charAt(str.length() - i - 1)) {
                notPal = true;
                break;
            }
        }

        if (notPal) {
            System.out.println("Given string is not palindrome!");
        } else {
            System.out.println("Given string is palindrome!");
        }

    }
}
