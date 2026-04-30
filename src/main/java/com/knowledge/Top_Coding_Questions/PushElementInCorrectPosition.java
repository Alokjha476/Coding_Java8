package com.knowledge.Top_Coding_Questions;

public class PushElementInCorrectPosition {
    private static int[] pushElementInCorrectPos(int[] arr, int elementToPush) {
        int n = arr.length;
        int[] newArr = new int[n + 1];
        int idx = 0;
        boolean isInserted = false;
        for (int i = 0; i < n; i++) {
            if (!isInserted && arr[i] > elementToPush) {
                newArr[idx] = elementToPush;
                isInserted = true;
                idx++;
            }
            newArr[idx++] = arr[i];
        }
        if (!isInserted) {
            newArr[idx] = elementToPush;
        }
        return newArr;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 6};
        int newElement = 4;
        int[] newArr = pushElementInCorrectPos(arr, newElement);
        // Print the new array
        for (int num : newArr) {
            System.out.print(num + " ");
        }
    }
}
