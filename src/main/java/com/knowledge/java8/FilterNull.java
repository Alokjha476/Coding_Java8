package com.knowledge.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class FilterNull {
    static void main() {
        List<String> list = Arrays.asList("A", null, "B", null, "C");
       // list.stream().filter(x-> x == null).forEach(System.out::println);
        list.stream().filter(Objects::isNull).forEach(System.out::println);

    }
}
