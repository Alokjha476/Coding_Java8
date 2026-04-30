package com.knowledge.java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Java 8 PartitioningBy example
// PartitioningBy is used to partition the elements of a stream into two groups based on a given predicate.
// It returns a Map with Boolean keys (true and false) and List values containing the elements that satisfy or do not satisfy the predicate.
public class PartitioningBy {
    public static void main(String[] args) {
        System.out.println("Java 8 PartitioningBy example");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Map<Boolean, List<Integer>> partitionedNumbers = numbers.stream().collect(Collectors.partitioningBy(num -> num % 5 == 0));
        System.out.println("Partitioned Numbers: " + partitionedNumbers);
    }
}
