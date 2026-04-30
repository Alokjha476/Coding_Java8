package com.knowledge.Top_Coding_Questions;

import java.util.HashSet;
import java.util.Set;

public class DeleteDuplicatesBySet {
    public static void main(String[] args) {
        Integer[] arr = {1, 2, 3, 4, 5,4,3,2,1,5,6,7,8,7,6};

        Set<Integer> set = new HashSet<>();

        for(int array : arr){
            set.add(array);

        }
        System.out.println(set);
    }
}
