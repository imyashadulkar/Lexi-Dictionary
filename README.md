# Lexi – Dictionary & Autocomplete Engine

A high-performance dictionary and autocomplete engine built with Java and Trie-based prefix searching.

Lexi provides efficient word lookup, prefix matching and autocomplete suggestions using a custom Trie implementation, backed by a dictionary containing over 370,000 English words.

## Overview

Lexi is a dictionary and autocomplete system designed to provide fast and efficient text-search capabilities.

At its core, Lexi uses a Trie (Prefix Tree) data structure to organize words by their shared prefixes. This enables efficient exact-word searches and prefix-based suggestions without scanning the entire dictionary for every request.

## Key Features

- **Dictionary Search:** Quickly determine whether a word exists.
- **Prefix Matching:** Identify whether a given prefix exists in the dictionary.
- **Autocomplete:** Generate suggestions based on user-provided prefixes.
- **Alphabetical Suggestions:** Return autocomplete results in alphabetical order.
- **Word Management:** Insert and delete words while preserving shared prefixes.
- **Dictionary Loading:** Load and index a large English-language dictionary.
- **Comprehensive Testing:** Unit and integration tests for core functionality.

## Technology Stack

| Technology | Usage |
|---|---|
| Java 21 | Core engine |
| Trie | Prefix-based search |
| HashMap | Character-to-node mapping |
| Maven | Build management |
| JUnit 5 | Automated testing |

## Architecture

Lexi uses a Trie-based architecture where each node represents a character and maintains references to its child nodes.

Each node contains:
- A `HashMap<Character, TrieNode>` for child references.
- An `isEndOfWord` flag to identify complete words.

Autocomplete suggestions are generated using Depth-First Search (DFS), followed by alphabetical sorting.

### Project Structure

```text
lexi-dictionary/
│
├── backend/
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │   ├── java/com/lexi/
│       │   │   ├── Main.java
│       │   │   ├── Trie.java
│       │   │   ├── TrieNode.java
│       │   │   ├── DictionaryLoader.java
│       │   │   └── TrieBenchmark.java
│       │   └── resources/
│       │       └── words_alpha.txt
│       └── test/
│           └── java/com/lexi/
│               ├── TrieTest.java
│               └── DictionaryLoaderTest.java
│
├── frontend/
└── README.md
```

## Performance Characteristics

Let `L` represent the length of the input word or prefix.

| Operation | Average Time Complexity |
|---|---|
| Insert | O(L) |
| Search | O(L) |
| Prefix Search | O(L) |
| Delete | O(L) |
| Autocomplete | O(L + V + S log S) |
| Count Words | O(N) |

Where:
- `V` represents the number of descendant nodes visited.
- `S` represents the number of autocomplete suggestions.
- `N` represents the total number of Trie nodes.

Trie space complexity is O(N).

## Dataset

Lexi currently uses the English Words dataset:

**Source:** [dwyl/english-words](https://github.com/dwyl/english-words)

- Indexed words: 370,105
- Format: Plain text
- Encoding: UTF-8
- Loading: Java classpath resources

## Initial Performance Measurement

| Metric | Result |
|---|---:|
| Dictionary size | 370,105 words |
| Initial loading time | 147.4 ms |

*Single-run measurement; actual performance depends on JVM warm-up, hardware and runtime conditions.*

## Setup and Execution

### Prerequisites

- Java 21+
- Apache Maven 3.x

### 1. Clone the repository

```bash
git clone <repository-url>
```

### 2. Navigate to the backend

```bash
cd lexi-dictionary/backend
```

### 3. Add the dictionary

Download `words_alpha.txt` from the [English Words dataset](https://github.com/dwyl/english-words) and place it inside:

```text
src/main/resources/words_alpha.txt
```

### 4. Build

```bash
mvn clean compile
```

### 5. Run

```bash
java -cp target/classes com.lexi.Main
```

### 6. Execute tests

```bash
mvn test
```

## Testing

Automated tests cover:

- Insertion and exact-word search.
- Prefix matching.
- Autocomplete generation.
- Alphabetical ordering.
- Deletion and shared-prefix preservation.
- Duplicate insertion.
- Null and empty input handling.
- Large dictionary integration.