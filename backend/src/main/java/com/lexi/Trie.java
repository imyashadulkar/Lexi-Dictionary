package com.lexi;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Trie {
    private TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    public void insert(String word) {

        if (word == null || word.isEmpty()) {
            return;
        }
        TrieNode current = root;
        for (char c : word.toCharArray()) {

            if (!current.children.containsKey(c)) {
                current.children.put(c, new TrieNode());
            }

            current = current.children.get(c);

        }
        current.isEndOfWord = true;
    }

    public boolean search(String word) {

        if (word == null || word.isEmpty()) {
            return false;
        }
        TrieNode current = root;
        for (char c : word.toCharArray()) {
            if (!current.children.containsKey(c)) {
                return false;
            }

            current = current.children.get(c);
        }

        return current.isEndOfWord;
    }

    public boolean startsWith(String prefix) {

        if (prefix == null) {
            return false;
        }
        TrieNode current = root;
        for (char c : prefix.toCharArray()) {

            if (!current.children.containsKey(c)) {
                return false;
            }

            current = current.children.get(c);

        }

        return true;
    }

    public List<String> autocomplete(String prefix) {

        if (prefix == null) {
            return new ArrayList<>();
        }
        List<String> suggestions = new ArrayList<>();
        TrieNode current = root;
        for (char c : prefix.toCharArray()) {
            if (!current.children.containsKey(c)) {
                return suggestions;
            }
            current = current.children.get(c);
        }

        dfs(current, prefix, suggestions);

        return suggestions;
    }

    private void dfs(TrieNode node, String word, List<String> suggestions) {

        // 1. Check if the current word is complete
        if (node.isEndOfWord) {
            suggestions.add(word);
        }

        // 2. Explore all child nodes
        for (Map.Entry<Character, TrieNode> entry : node.children.entrySet()) {

            char ch = entry.getKey();
            TrieNode child = entry.getValue();

            // 3. Recursively explore the child
            dfs(child, word + ch, suggestions);
        }
    }

    public void delete(String word) {
        if (word == null || word.isEmpty()) {
            return;
        }
        delete(root, word, 0);
    }

    private boolean delete(TrieNode current, String word, int index) {

        if (index == word.length()) {
            if (!current.isEndOfWord) {
                return false;
            }

            current.isEndOfWord = false;

            return current.children.isEmpty();
        }

        char ch = word.charAt(index);

        if (!current.children.containsKey(ch)) {
            return false;
        }

        TrieNode child = current.children.get(ch);

        boolean shouldDeleteChild = delete(child, word, index + 1);

        if (shouldDeleteChild) {
            current.children.remove(ch);
        }
        return !current.isEndOfWord && current.children.isEmpty();
    }

    public int countWords() {
        return countWords(root);
    }

    private int countWords(TrieNode node) {

        int count = 0;

        // Count current node if it represents a complete word
        if (node.isEndOfWord) {
            count++;
        }

        // Explore all children
        for (TrieNode child : node.children.values()) {
            count += countWords(child);
        }

        return count;
    }
}