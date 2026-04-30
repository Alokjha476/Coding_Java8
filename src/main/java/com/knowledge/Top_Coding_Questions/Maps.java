package com.knowledge.Top_Coding_Questions;

import java.util.HashMap;
import java.util.Map;

public class Maps {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "one");
        map.put(2, "two");
        int hash = map.hashCode(); // decide the bucket index for the key-value pair
        System.out.println("Hash code of the map: " + hash);
        int index= hash & (16 - 1); // decide the bucket index for the key-value pair, 16 is the default capacity of the map
        System.out.println("Index in the bucket array: " + index);


    }

}
