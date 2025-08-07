package com.assignment.qa;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WordAnalyzerTest {

    WordAnalyzer analyzer = new WordAnalyzer();

    @Test
    void testIsPalindrome() {
        assertTrue(analyzer.isPalindrome("Racecar"));
        assertFalse(analyzer.isPalindrome("Java"));
    }

    @Test
    void testAreAnagrams() {
        assertTrue(analyzer.areAnagrams("listen", "silent"));
        assertFalse(analyzer.areAnagrams("apple", "orange"));
    }
}