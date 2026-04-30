package com.knowledge.practice;

import java.util.*;

public class RemoveDuplicates {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        List<Integer> list2 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        list.add(1);
        list.add(2);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(3);
        list.addAll(list2);

        Set<Integer> set = new HashSet<>(list);
        System.out.print(set + " ");
    }
}
