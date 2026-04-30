package com.knowledge.practice.mapCodings;

public class FindLargeString {
    public static void main(String[] args) {
        String str = "My name is Alok Kumar";
        String[] stringArray = str.split(" ");
        String smallString = stringArray[0];
        int idx = 0;
        for (int i = 1; i < stringArray.length ; i++) {
            if (stringArray[i].length() > smallString.length()) {
                idx = i;
            }

        }
        System.out.println(stringArray[idx]);
    }
}
