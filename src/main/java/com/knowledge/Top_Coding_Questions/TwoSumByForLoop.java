package com.knowledge.Top_Coding_Questions;
// find the index of the two numbers such that they add up to a specific target. You may assume that each input would have exactly one solution, and you may not use the same element twice. You can return the answer in any order.
public class TwoSumByForLoop {
    private static int[] twoSum(int[] numbs, int target) {

        for (int i = 0; i < numbs.length; i++) {
            for (int j = i + 1; j < numbs.length; j++) {
                if (numbs[i] + numbs[j] == target) {
                    return new int[]{i, j};
                }
            }

        }
        return new int[]{};

    }
    public static void main(String[] args) {

        int [] numbs = {2, 11, 11, 15,7};
        int target = 9;
        int[] result = twoSum(numbs, target); // Output: [0, 4]
        System.out.println("Indices: " + result[0] + ", " + result[1]);
    }


}
