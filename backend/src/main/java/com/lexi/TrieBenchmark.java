package com.lexi;

import java.io.IOException;

public class TrieBenchmark {

    public static void main(String[] args) throws IOException {

        Trie trie = new Trie();
        DictionaryLoader loader = new DictionaryLoader();

        long startTime = System.nanoTime();

        int wordCount = loader.loadDictionary(trie);

        long endTime = System.nanoTime();

        double executionTime =
                (endTime - startTime) / 1_000_000_000.0;

        System.out.println("Words loaded: " + wordCount);
        System.out.println("Loading time: " + executionTime + " seconds");
    }
}