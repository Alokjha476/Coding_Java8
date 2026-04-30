package com.knowledge.Loops;

public class PatternCenterAligned {
    private static void centerAligned(int n) {

        for (int i = 1; i <= n ; i++) {

            for (int j = 0; j <n-i; j++) {
                //spaces
                System.out.print(" ");

            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                if (j % 2 == 1) {
                    System.out.print("1");
                } else {
                    System.out.print("0");
                }
            }
            System.out.println();


        }

    }
    public static void main(String[] args) {
        int n  = 4;
        centerAligned(n);
    }


}
