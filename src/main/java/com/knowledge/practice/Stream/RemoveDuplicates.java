package com.knowledge.practice.Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//How do you remove duplicate elements using streams?
public class RemoveDuplicates {
    public static void main(String[] args) {
        List<Integer> number = Arrays.asList(1, 2, 2, 3, 4, 5, 4, 5, 6, 7, 1, 2);
        List<Integer> distinct = number.stream().sorted().distinct().collect(Collectors.toList());
        distinct.forEach(e -> System.out.print(e + " "));
    }
}
