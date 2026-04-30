package com.knowledge.Top_Coding_Questions;

public class PrimeNumber {
    public static int countMegaPrimeNumber(int left, int right) {
        int count = 0;
        for (int i = left; i <= right; i++) {
            if (isPrime(i) && hasOnlyPrimeDigits(i)) {
                count++;
            }

        }
        return count;

    }

    public static boolean isPrime(int num) {
        if (num < 2) return false;

        for (int i = 2; i <= Math.sqrt(num) / 2; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public static boolean hasOnlyPrimeDigits(int number) {

        while (number > 0) {
            int digit = number % 10;
            if (digit == 2 || digit == 3 || digit == 5 || digit == 7) {
                return true;
            }
            number /= 10;
        }

        return false;
    }

    public static void main(String[] args) {
        int left =  1;
        int right = 9;
        int result = countMegaPrimeNumber(left, right);
        System.out.println("Count of mega prime numbers between " + left + " and " + right + ": " + result);

    }
}
