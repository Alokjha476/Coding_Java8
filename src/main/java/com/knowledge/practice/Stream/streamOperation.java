package com.knowledge.practice.Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class streamOperation {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
// count
        long list1 = list.stream().count();
        System.out.println(list1);
        // min and max
        list.stream().min(Integer::compareTo).ifPresent(System.out::println);
        list.stream().max((a, b) -> a.compareTo(b)).ifPresent(System.out::println);


        // reduce
        list.stream().reduce(Integer::sum).ifPresent(System.out::println);

        // find first
        list.stream().filter(num -> num % 2 == 0).findFirst().ifPresent(System.out::println);

        // find any
        list.stream().filter(num -> num % 2 == 0).findAny().ifPresent(System.out::println);


        //List me se first number find karo jo 5 se bada hai

        list.stream().filter(num-> num> 5).findFirst().ifPresent(System.out::println);
    }
}
