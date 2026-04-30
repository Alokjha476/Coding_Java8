package com.knowledge.interview_asked_java8;

import java.util.Arrays;

//Reverse a String using Java 8
public class ReverseString {
    public static void main(String[] args) {
        String str = "programming";

        StringBuilder reverse = new StringBuilder(str);
        StringBuilder sb = reverse.reverse();
        System.out.println(sb.toString());
    }
}
