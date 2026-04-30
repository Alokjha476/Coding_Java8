package com.knowledge.string;
// remove duplicates from string by logic
public class RemoveDuplicates {

    public static void main(String[] args) {

        String str = "abcddcba";
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        boolean[] visited = new boolean[256]; // Assuming ASCII character set

        for (char c : charArray) {
            if (!visited[c]) {
                visited[c] = true;
                sb.append(c);

            }
        }
        System.out.println(sb.toString());

    }
}
