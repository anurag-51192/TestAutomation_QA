package com.assignment.qa;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DictionaryService dict = new DictionaryService();
        WordAnalyzer analyzer = new WordAnalyzer();

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter 1 or 2 words:");
        String input = scanner.nextLine().trim();
        String[] words = input.split("\\s");

        if (words.length == 1) {
            String word = words[0];
            System.out.println("Is English word? " + dict.isEnglishWord(word));
            System.out.println("Is palindrome? " + analyzer.isPalindrome(word));
        } else if (words.length == 2) {
            String word1 = words[0], word2 = words[1];
            System.out.println("Word 1 valid? " + dict.isEnglishWord(word1));
            System.out.println("Word 2 valid? " + dict.isEnglishWord(word2));
            System.out.println("Are anagrams? " + analyzer.areAnagrams(word1, word2));
        } else {
            System.out.println("Please enter 1 or 2 words only.");
        }
        scanner.close();
    }
}