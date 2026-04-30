package com.knowledge.Top_Coding_Questions;

public class FindTargetNumber {
    public static int findTargetIndex(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid; // Target found
            } else if (arr[mid] < target) {
                left = mid + 1; // Search in the right half
            } else {
                right = mid - 1; // Search in the left half
            }
        }

        return -1; // Target not found
    }

    public static void main(String[] args) {
        int [] arr = {2, 3, 5, 7, 11, 13, 17, 19};
        int target = 17;

        int result = findTargetIndex(arr, target);
        System.out.println(result);
    }
}
