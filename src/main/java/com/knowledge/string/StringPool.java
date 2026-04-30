package com.knowledge.string;

public class StringPool {
    public static void main(String[] args) {
        String str = new String("alok");
        String str1 = new String("alok");
        System.out.println(str == str1); // false
        String str2 = "alok";
        String str3 = "alok";
        System.out.println(str2 == str3); // true
        if (str.equals(str1)) {
            System.out.println("str and str1 are equal");
        }
    }
}
