package com.knowledge.sortings;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ListSort {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 4, 5, 6, 7, 8, 9, 10);
        // list.stream().sorted().forEach(a-> System.out.print(a + " "));
        //  list.sort((a, b) -> b.compareTo(a));
        System.out.println(list);

        // list.sort(Collections.reverseOrder());
        // remove duplicate and sort
        List<Integer> le = list.stream().distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(le);


    }
}
