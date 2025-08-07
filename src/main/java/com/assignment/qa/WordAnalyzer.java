package com.assignment.qa;

import java.util.Arrays;

public class WordAnalyzer {

    public boolean isPalindrome(String word) {
        String cleaned = word.toLowerCase().replaceAll("[^a-z]", "");
        return cleaned.equals(new StringBuilder(cleaned).reverse().toString());
    }

    public boolean areAnagrams(String word1, String word2) {
        char[] a = word1.toLowerCase().toCharArray();
        char[] b = word2.toLowerCase().toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }
}