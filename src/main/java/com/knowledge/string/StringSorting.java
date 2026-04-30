package com.knowledge.string;

import java.util.Arrays;

public class StringSorting {
    public static void main(String[] args) {
        String[] array = {"Munnakka","apple", "papaya", "banana", "grapefruit", "kiwi", "pineapple"};
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                if (array[j].compareToIgnoreCase(array[j + 1]) > 0) {
                    String temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;

                }
            }
        }
        for (String str : array) {
            System.out.println(str);
        }

    }
}
