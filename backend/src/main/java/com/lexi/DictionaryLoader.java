package com.lexi;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class DictionaryLoader {
    public int loadDictionary(Trie trie) throws IOException {

        int count = 0;

        InputStream inputStream = getClass()
                .getClassLoader()
                .getResourceAsStream("words_alpha.txt");

        // System.out.println("Classpath: " +
        // getClass().getClassLoader());

        // System.out.println("Resource URL: " +
        // getClass().getClassLoader().getResource("words_alpha.txt"));

        // InputStream inputStream = getClass()
        // .getClassLoader()
        // .getResourceAsStream("words_alpha.txt");

        if (inputStream == null) {
            throw new IOException("Dictionary file not found!");
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String word = line.trim();

                if (!word.isEmpty()) {
                    trie.insert(word);
                    count++;
                }
            }
        }

        return count;
    }
}
