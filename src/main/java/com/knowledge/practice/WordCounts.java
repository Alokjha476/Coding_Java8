package com.knowledge.practice;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

// find the word counts in given string
public class WordCounts {
    public static void main(String[] args) {
        String sentence = "My name is alok kumar . kumar is very famous word";
        String [] words = sentence.split(" ");

        int length = words.length;
        System.out.println(length); // words 10

        // reverse of the sentence
        StringBuilder sb = new StringBuilder();
        for (int i = words.length-1; i >= 0 ; i--) {
            sb.append(words[i]).append(" ");

        }
        System.out.println(sb.toString());

        // reverse of every character
        String reversed = "";
        for (int i = sentence.length()-1; i >= 0  ; i--) {
            reversed = reversed + sentence.charAt(i);


        }
        System.out.println(reversed);

        //find the duplicate word and occurrence
        Map<String, Integer> map = new LinkedHashMap<>();
        for(String word : words){
            map.put(word,map.getOrDefault(word,0)+1);
        }
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            int value =   entry.getValue();
            if (value >= 2){
                System.out.print(entry.getKey()+ " = " + value  + ", ");

            }
        }

    }



}
