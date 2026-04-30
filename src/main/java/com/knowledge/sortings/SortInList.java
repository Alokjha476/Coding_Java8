package com.knowledge.sortings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// sort the list by name and roll no
public class SortInList {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("alok", "car", "zebra", "dog", "boy", "fan");

       // list.stream().sorted().forEach(System.out::println);
        list.sort((a,b) -> a.compareTo(b));
        System.out.println(list);
    }
}
