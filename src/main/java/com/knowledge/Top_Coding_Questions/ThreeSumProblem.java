package com.knowledge.Top_Coding_Questions;

public class ThreeSumProblem {
    public static void main(String[] args) {
        int[] array = {1, 2, 2, 3, 4, 1, 4, 5, 8};
        int target = 4;
        outer:
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                for (int k = j + 1; k < array.length; k++) {
                    int sum = array[i] + array[j] + array[k];
                    if (sum == target) {
                        System.out.println(i + " " + j + " " + k);
                        break outer;
                    }
                }

            }

        }

    }
}
