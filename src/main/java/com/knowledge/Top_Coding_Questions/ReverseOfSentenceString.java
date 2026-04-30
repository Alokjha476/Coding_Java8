package com.knowledge.Top_Coding_Questions;

public class ReverseOfSentenceString {
    public static void main(String[] args) {
        String str = "Welcome to the world of Java";
        String[] stringArray = str.split(" ");
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = stringArray.length - 1; i >= 0; i--) {

            stringBuilder.append(stringArray[i]).append(" ");


        }

        System.out.println(stringBuilder);
    }
}
