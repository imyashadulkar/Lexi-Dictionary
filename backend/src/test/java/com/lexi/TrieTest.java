package com.lexi;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TrieTest {

    private Trie trie;

    @BeforeEach
    void setUp() {
        trie = new Trie();
    }

    @Test
    void testInsertAndSearch() {
        trie.insert("apple");

        assertTrue(trie.search("apple"));
        assertFalse(trie.search("app"));
    }

    @Test
    void testStartsWith() {
        trie.insert("apple");

        assertTrue(trie.startsWith("app"));
        assertFalse(trie.startsWith("xyz"));
    }

    @Test
    void testAutocomplete() {
        trie.insert("app");
        trie.insert("apple");
        trie.insert("application");
        trie.insert("bat");

        List<String> results = trie.autocomplete("app");

        assertEquals(3, results.size());
        assertTrue(results.contains("app"));
        assertTrue(results.contains("apple"));
        assertTrue(results.contains("application"));
    }

    @Test
    void testDelete() {
        trie.insert("app");
        trie.insert("apple");

        trie.delete("app");

        assertFalse(trie.search("app"));
        assertTrue(trie.search("apple"));
    }

    @Test
    void testCountWords() {
        trie.insert("app");
        trie.insert("apple");
        trie.insert("application");

        assertEquals(3, trie.countWords());
    }

    @Test
    void testDuplicateInsertion() {
        trie.insert("apple");
        trie.insert("apple");

        assertEquals(1, trie.countWords());
    }

    @Test
    void testAutocompleteNoMatches() {
        trie.insert("apple");
        trie.insert("application");

        List<String> results = trie.autocomplete("xyz");

        assertTrue(results.isEmpty());
    }

    @Test
    void testAutocompleteEmptyPrefix() {
        trie.insert("apple");
        trie.insert("app");
        trie.insert("bat");

        List<String> results = trie.autocomplete("");

        assertEquals(3, results.size());
    }

    @Test
    void testDeleteNonexistentWord() {
        trie.insert("apple");
        trie.insert("application");

        trie.delete("orange");

        assertTrue(trie.search("apple"));
        assertTrue(trie.search("application"));
        assertEquals(2, trie.countWords());
    }

    @Test
    void testDeleteSharedPrefix() {
        trie.insert("app");
        trie.insert("apple");
        trie.insert("application");

        trie.delete("app");

        assertFalse(trie.search("app"));
        assertTrue(trie.search("apple"));
        assertTrue(trie.search("application"));
        assertEquals(2, trie.countWords());
    }

    @Test
    void testCaseSensitivity() {
        trie.insert("Apple");

        assertTrue(trie.search("Apple"));
        assertFalse(trie.search("apple"));
        assertFalse(trie.search("APPLE"));
    }

    @Test
    void testDeleteLastWord() {
        trie.insert("apple");

        trie.delete("apple");

        assertFalse(trie.search("apple"));
        assertEquals(0, trie.countWords());
        assertFalse(trie.startsWith("app"));
    }

    @Test
    void testInsertInvalidWords() {
        trie.insert(null);
        trie.insert("");

        assertEquals(0, trie.countWords());
    }

    @Test
    void testStartsWithNull() {
        assertFalse(trie.startsWith(null));
    }

    @Test
    void testStartsWithEmptyPrefix() {
        trie.insert("apple");

        assertTrue(trie.startsWith(""));
    }

    @Test
    void testAutocompleteNullPrefix() {
        trie.insert("apple");

        List<String> results = trie.autocomplete(null);

        assertNotNull(results);
        assertTrue(results.isEmpty());
    }
}