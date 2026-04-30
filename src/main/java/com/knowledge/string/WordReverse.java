package com.knowledge.string;

public class WordReverse {
    public static void main(String[] args) {
        String sentence = "My name is Alok Kumar  ";
        String [] words = sentence.split(" ");
        String newWord = " ";
        for (int i = words.length-1; i >= 0 ; i--) {
            newWord = newWord + words[i] + " ";

        }
        System.out.println(newWord);
    }

}
