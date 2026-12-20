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
}