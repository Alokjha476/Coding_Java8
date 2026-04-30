package com.knowledge.practice.Stream;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

// .How do you find duplicate elements using streams?
public class FindDuplicates {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 2, 3, 4, 5, 6, 6, 7, 8, 7, 8, 9, 10);
        HashSet<Integer> seen = new HashSet<>(list);
        List<Integer> duplicates = list.stream()
                .filter(n -> !seen.add(n))  // add false return karta hai agar already exist kare
                .collect(Collectors.toList());
        System.out.println(duplicates);


    }
}
