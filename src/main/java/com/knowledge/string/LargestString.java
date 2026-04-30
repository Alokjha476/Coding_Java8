package com.knowledge.string;

import java.util.Arrays;

public class LargestString {
    public static void main(String[] args) {
        String [] array = {"apple", "banana", "grapefruit", "kiwi","zap"};
        String largest = array[0];

        // using stream api
        String largestss = Arrays.stream(array).max((a,b)-> a.length() - b.length()).get();
       // System.out.println(largestss);

        String largests = Arrays.stream(array).max( String:: compareTo).get();
        //System.out.println(largests);

        for (String str : array){
            if (str.compareTo(largest)>0){ // compareTo compare char wise
                 largest = str;

            }
        }
        System.out.println(largest);
    }
}
