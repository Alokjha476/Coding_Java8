package com.knowledge.practice;
//How do you reverse a string in Java
public class ReverseString {
    public static void main(String[] args) {
        String str = "aman";
        String reversed = "";
        for (int i = str.length()-1; i >= 0 ; i--) {
            reversed += str.charAt(i);

        }
        System.out.println(reversed);
    }
}
