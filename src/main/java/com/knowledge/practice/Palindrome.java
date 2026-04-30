package com.knowledge.practice;
//How do you check if a string is a palindrome?
public class Palindrome {
    public static void main(String[] args) {
        String str1 = "man";
        StringBuilder sb = new StringBuilder(str1);
        System.out.println(sb.reverse());
        if (str1.equals(sb.toString())) {
            System.out.println("String are palindrome");
        }
        else {
            System.out.println("String are not palindrome");
        }


    }
}
