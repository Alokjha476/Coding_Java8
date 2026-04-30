package com.knowledge.practice.Stream;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

// find the even number from the list and print it
public class Filters {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3,3,4, 4, 5, 6, 7, 8, 9, 10);
        Predicate<Integer> isEven = e -> e % 2 == 0;
       list.stream().filter(isEven).forEach(num-> System.out.println(num + " is even number"));

       // filter the string which starts with "A"
       List<String> names = Arrays.asList("Alice", "Eve", "Charlie", "David", "Bob", "Frank", "Grace", "Heidi", "Ivan", "Judy");
       Predicate<String> startsWithA = name -> name.startsWith("A");
       names.stream().filter(startsWithA).forEach(name-> System.out.println(name + " starts with A"));
    names.stream().filter(namee->namee.toLowerCase().endsWith("e")).forEach(name-> System.out.println(name + " ends with e"));

        // sorted operations

    names.stream().sorted().forEach(name-> System.out.print(name + " , "));

    //Ek list di hui hai jisme duplicates hain. Unique elements print karo.
    List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 3, 2, 1);
    numbers.stream().distinct().forEach(num-> System.out.print(num + ","));
        System.out.println();

    //5️⃣ limit()
        //
        //Question:
        //Ek list di hui hai. Sirf first 3 elements print karo.

        numbers.stream().limit(3).forEach(num-> System.out.print(num + ","));
        System.out.println();

        //List me se even numbers filter karo → square nikalo → sort karo → list me collect karo
        List<Integer> numbers2 = Arrays.asList(1, 2, 3, 4, 5, 3, 2, 1);

        numbers2.stream().filter(num-> num%2==0).distinct().map(num-> num*num).sorted().forEach(num-> System.out.print(num + ","));
    }



}
