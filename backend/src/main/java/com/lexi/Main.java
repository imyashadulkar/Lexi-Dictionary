package com.lexi;

public class Main {
    public static void main(String[] args) {
        Trie trie = new Trie();

        trie.insert("app");
        trie.insert("apple");
        trie.insert("application");
        trie.insert("apt");
        trie.insert("bat");

        // Test autocomplete
        System.out.println("Autocomplete for app:");
        System.out.println(trie.autocomplete("app"));

        System.out.println("Autocomplete for ap:");
        System.out.println(trie.autocomplete("ap"));

        System.out.println("Autocomplete for bat:");
        System.out.println(trie.autocomplete("bat"));

        System.out.println("Autocomplete for xyz:");
        System.out.println(trie.autocomplete("xyz"));

        trie.delete("apple");

        trie.delete("orange");

        System.out.println(trie.search("apple"));
        System.out.println(trie.search("app"));
        System.out.println(trie.search("application"));
        System.out.println(trie.autocomplete("app"));

        trie.insert("app");
        trie.insert("apple");
        trie.insert("application");
        trie.insert("apt");
        trie.insert("bat");

        System.out.println(trie.countWords());
    }
}