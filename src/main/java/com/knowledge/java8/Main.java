package com.knowledge.java8;

import java.util.*;
import java.util.stream.*;

record Students(String name, int age) {
    // Compact constructor (validation)
    public Students {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        List<Students> studentsList = List.of(new Students("Alok", 25), new Students("Amit", 22), new Students("Rahul", 25));

        // find the age 21> student

        List<Students> newStu = studentsList.stream().filter(s -> s.age() > 20).collect(Collectors.toList());
        newStu.forEach(System.out::println);

        System.out.println("Sorting by Age:");
        studentsList.stream().sorted(Comparator.comparing(Students::age)).forEach(System.out::println);

        System.out.println("Sorting by Name:");
        studentsList.stream().sorted((a, b) -> a.name().compareTo(b.name())).forEach(System.out::println);

        System.out.println("Find the max age student");
        Students students = studentsList.stream().max(Comparator.comparing(Students::age)).get();
        System.out.println(students);

        System.out.println("Find the min age student");
        Students students1 = studentsList.stream().min(Comparator.comparing(Students::age)).get();
        System.out.println(students1);

        System.out.println("Find the min age student");
        studentsList.stream().min(Comparator.comparing(Students::age)).ifPresent(System.out::println);

        System.out.println("Create the Group on age basis: using groupingBy");
        Map<Integer, List<String>> map = studentsList.stream().collect(Collectors.groupingBy(Students::age, Collectors.mapping(Students::name, Collectors.toList())));
        System.out.println(map);

        System.out.println("Create the partition on age basis: using partitioningBy");
        Map<Boolean, List<Students>> partitioning = studentsList.stream().collect(Collectors.partitioningBy(s -> s.age() > 21));
        System.out.println(partitioning);
        //output {false=[], true=[Students[name=Alok, age=25], Students[name=Amit, age=22], Students[name=Rahul, age=25]]}

        System.out.println("find the name only using name in this student obj");
        studentsList.stream().map(Students::name).forEach(System.out::println);

        System.out.println("transform data + flatten");
        List<Character> chars =
                studentsList.stream()
                        .flatMap(s -> s.name().chars().mapToObj(c -> (char)c))
                        .toList();

        System.out.println(chars);
    }
}