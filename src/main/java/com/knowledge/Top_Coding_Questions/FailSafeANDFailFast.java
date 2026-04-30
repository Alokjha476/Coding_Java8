package com.knowledge.Top_Coding_Questions;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/*Fail-Fast iterators throw ConcurrentModificationException on
structural changes, while Fail-Safe iterators work on a copy of the collection
and do not throw exceptions.*/

public class FailSafeANDFailFast {
    public static void main(String[] args) {
        //HashMap<Integer, Integer> map = new HashMap<>();// ConcurrentModificationException
        ConcurrentHashMap<Integer, Integer> map = new ConcurrentHashMap<>();// work on copy not a original map
        map.put(1, 1);
        map.put(2, 2);
        map.put(3, 3);

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
            map.put(4, 4);
        }
    }
}
