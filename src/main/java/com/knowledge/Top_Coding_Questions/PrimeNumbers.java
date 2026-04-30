package com.knowledge.Top_Coding_Questions;

// find the 1 to 100 prime numbers
public class PrimeNumbers {
    public static boolean isPrime(int number) {
        if (number < 2) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;

    }

    public static void main(String[] args) {
        int count = 0;
        for (int i = 0; i <= 100; i++) {
            if (isPrime(i)) {
                count++;
                System.out.print(i + " ");
            }
        }
        System.out.println("\nTotal prime numbers between 1 and 100: " + count);

    }
}
