package com.knowledge.Top_Coding_Questions;

public class FindOccurString {
    public static void main(String[] args) {
        String str = "abbaacda";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            int count = 1;

            while (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
                i++;

            }

                sb.append(str.charAt(i)).append(count);

        }
        System.out.println(sb);
    }
}