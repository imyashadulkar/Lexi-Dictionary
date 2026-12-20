package com.lexi;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class DictionaryLoaderTest {
    @Test
    void testDictionaryIntegration() throws IOException {

        Trie trie = new Trie();
        DictionaryLoader loader = new DictionaryLoader();

        int loadedWords = loader.loadDictionary(trie);

        // Verify dictionary loading
        assertTrue(loadedWords > 300_000);

        // Verify word count
        assertEquals(loadedWords, trie.countWords());

        // Verify search
        assertTrue(trie.search("apple"));
        assertTrue(trie.search("computer"));

        // Verify prefix search
        assertTrue(trie.startsWith("app"));

        // Verify autocomplete
        List<String> suggestions = trie.autocomplete("app");

        assertTrue(suggestions.contains("apple"));

        // Verify alphabetical ordering
        List<String> sortedSuggestions = suggestions.stream()
                .sorted()
                .toList();

        assertEquals(sortedSuggestions, suggestions);
    }
}
