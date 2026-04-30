package com.knowledge.practice.Stream;
//.How do you find the top K elements using Java Streams?
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class KthElement {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 5, 4, 2, 7, 6, 8);
        int k = 2;
        // highest 2 no

        List<Integer> kth = list.stream()
                .sorted(Collections.reverseOrder())
                .distinct()
                .limit(k)
                .collect(Collectors.toList());

        System.out.print(kth + " ");
    }
}
