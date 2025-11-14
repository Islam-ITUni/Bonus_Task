Overview
This repository contains a complete Java implementation of the Rabin-Karp string searching algorithm using polynomial rolling hash. The algorithm efficiently finds patterns in text by leveraging hashing techniques to reduce unnecessary character comparisons.

Project Structure
text
rabin-karp-implementation/
├── src/
│   └── RabinKarp.java          # Main algorithm implementation
├── samples/                    # Test cases
│   ├── short_test.txt          # Short string test (11 characters)
│   ├── medium_test.txt         # Medium string test (65 characters)
│   └── long_test.txt           # Long string test (193 characters)
├── REPORT.md                   # Detailed implementation report
└── README.md                   # This file
Algorithm Features
Polynomial Rolling Hash with base 256 and prime modulus 101

Sliding Window Approach with O(1) hash updates

Hash Collision Handling through character verification

File-based Testing for flexible test scenarios

Complexity Analysis
Time Complexity: O(n + m) average case, O(n × m) worst case

Space Complexity: O(1) auxiliary space

Requirements
Java 8 or higher

No external dependencies

How to Run
1. Compile the Code
bash
javac src/RabinKarp.java
2. Run the Tests
bash
java -cp src RabinKarp
3. Expected Output
text
Rabin-Karp Algorithm - Testing from Samples Folder
==================================================

TEST: SHORT STRING
Text: "hello world"
Pattern: "world"
Text length: 11 characters
Found at indices: [6]

TEST: MEDIUM STRING
Text: "The quick brown fox jumps over the lazy dog then goes to the park"
Pattern: "the"
Text length: 65 characters
Found at indices: [31, 44, 57]

TEST: LONG STRING
Text: "String searching algorithms are essential in computer science..."
Pattern: "algorithm"
Text length: 193 characters
Found at indices: [17, 78]
Test Cases
The implementation includes three comprehensive test cases:

Short String (11 chars): Basic functionality test

Medium String (65 chars): Multiple occurrences test

Long String (193 chars): Performance with substantial input

Sample File Format
Each test file contains:

Line 1: Text string to search within

Line 2: Pattern string to search for

Example (samples/short_test.txt):

text
hello world
world
Key Methods
search(String text, String pattern) - Main algorithm entry point

calculateHash() - Computes polynomial rolling hash

recalculateHash() - Efficient rolling hash updates

verifyMatch() - Handles hash collisions

Advantages
Efficient for multiple pattern searches

Simple implementation with clear logic

Good average-case performance

Memory efficient

Limitations
Worst-case performance with many hash collisions

Case-sensitive implementation

Performance dependent on hash function quality