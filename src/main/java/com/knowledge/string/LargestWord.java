package com.knowledge.string;

public class LargestWord {
    public static void main(String[] args) {
        String sentence = "Java is a programming language";
        String[] array = sentence.split(" "); // convert into array
        String longestString = "";
        for (String str : array){
            if (str.length() > longestString.length()){
                longestString = str;
            }
        }
        System.out.println(longestString);
    }
}
