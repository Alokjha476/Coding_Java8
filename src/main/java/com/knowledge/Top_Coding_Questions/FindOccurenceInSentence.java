package com.knowledge.Top_Coding_Questions;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class FindOccurenceInSentence {
    public static void main(String[] args) {
        String [] strArray = {"Apple","Banana", "Banana", "Apple", "Papaya"};
        Map<String, Integer> map = new HashMap<String, Integer>();
        for(String s : strArray){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        //System.out.println(map);
        for(Map.Entry<String, Integer> entry : map.entrySet()){
            int count = entry.getValue();
            if (count > 1){
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }



        }
    }
}
