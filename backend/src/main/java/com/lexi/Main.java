package com.lexi;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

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
    }

    private static class Trie {
        private final Node root = new Node();

        void insert(String word) {
            Node node = root;
            for (char character : word.toCharArray()) {
                node = node.children.computeIfAbsent(character, key -> new Node());
            }
            node.isWord = true;
        }

        List<String> autocomplete(String prefix) {
            Node node = root;
            for (char character : prefix.toCharArray()) {
                node = node.children.get(character);
                if (node == null) {
                    return new ArrayList<>();
                }
            }

            List<String> matches = new ArrayList<>();
            collect(node, new StringBuilder(prefix), matches);
            return matches;
        }

        private void collect(Node node, StringBuilder word, List<String> matches) {
            if (node.isWord) {
                matches.add(word.toString());
            }
            for (Map.Entry<Character, Node> child : node.children.entrySet()) {
                word.append(child.getKey());
                collect(child.getValue(), word, matches);
                word.deleteCharAt(word.length() - 1);
            }
        }

        private static class Node {
            private final Map<Character, Node> children = new TreeMap<>();
            private boolean isWord;
        }
    }
}