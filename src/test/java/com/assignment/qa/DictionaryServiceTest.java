package com.assignment.qa;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DictionaryServiceTest {

    DictionaryService service = new DictionaryService();

    @Test
    void testIsEnglishWord() {
        assertTrue(service.isEnglishWord("hello"));
        assertFalse(service.isEnglishWord("asdfghjk"));  // Likely not a word
    }
}