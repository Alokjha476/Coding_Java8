package com.knowledge.interview_asked_java8;

import java.util.*;
import java.util.stream.Collectors;

public class findDuplicatesInList {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 5, 6, 7, 7, 8, 9, 10);
        Set<Integer> seen = new HashSet<>();

        List<Integer> duplictes = list.stream().filter(n -> !seen.add(n)).collect(Collectors.toList());
        duplictes.forEach(System.out::println);
    }


}
