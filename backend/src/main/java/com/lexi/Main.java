package com.lexi;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        Trie trie = new Trie();
        DictionaryLoader loader = new DictionaryLoader();

        int count = loader.loadDictionary(trie);

        System.out.println("Words loaded: " + count);

        System.out.println("Search apple: " + trie.search("apple"));

        System.out.println("Search computer: " + trie.search("computer"));

        System.out.println("Total words in Trie: " + trie.countWords());

        System.out.println("Autocomplete for app:");

        List<String> suggestions = trie.autocomplete("app");

        for (String word : suggestions) {
            System.out.println(word);
        }

        System.out.println("Before deletion:");
        System.out.println("apple: " + trie.search("apple"));
        System.out.println("application: " + trie.search("application"));

        trie.delete("apple");

        System.out.println("After deletion:");
        System.out.println("apple: " + trie.search("apple"));
        System.out.println("application: " + trie.search("application"));
        // trie.insert("app");
        // trie.insert("apple");
        // trie.insert("application");
        // trie.insert("apt");
        // trie.insert("bat");

        // // Test autocomplete
        // System.out.println("Autocomplete for app:");
        // System.out.println(trie.autocomplete("app"));

        // System.out.println("Autocomplete for ap:");
        // System.out.println(trie.autocomplete("ap"));

        // System.out.println("Autocomplete for bat:");
        // System.out.println(trie.autocomplete("bat"));

        // System.out.println("Autocomplete for xyz:");
        // System.out.println(trie.autocomplete("xyz"));

        // trie.delete("apple");

        // trie.delete("orange");

        // System.out.println(trie.search("apple"));
        // System.out.println(trie.search("app"));
        // System.out.println(trie.search("application"));
        // System.out.println(trie.autocomplete("app"));

        // trie.insert("app");
        // trie.insert("apple");
        // trie.insert("application");
        // trie.insert("apt");
        // trie.insert("bat");

        // System.out.println(trie.countWords());
    }
}