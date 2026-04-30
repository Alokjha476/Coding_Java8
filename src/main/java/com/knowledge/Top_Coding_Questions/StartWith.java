package com.knowledge.Top_Coding_Questions;

import java.util.Arrays;
import java.util.List;

public class StartWith {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("aman", "alok", "Nand", "mohan", "kanchan", "zanam");
        String newString = " ";
        // find the string starts with k
        for (String str : list) {
            if (str.startsWith("k")){
                System.out.println(str);
            }
            else if (str.endsWith("k")){
                System.out.println(str);

            }

            if (str.compareTo(newString) >0){
                newString = str;
            }




        }
        System.out.println(newString);


    }
}
