1. Introduction
This report documents the implementation and testing of the Rabin-Karp string searching algorithm using polynomial rolling hash. The algorithm was chosen for its efficiency in pattern matching and its elegant use of hashing to reduce unnecessary character comparisons.

The Rabin-Karp algorithm was developed by Michael O. Rabin and Richard M. Karp in 1987. It uses a rolling hash function to efficiently search for patterns in text, making it particularly useful for multiple pattern searches and large text processing applications.

2. Implementation Details
2.1 Algorithm Overview
The Rabin-Karp algorithm employs a sliding window approach with polynomial rolling hashing. The key insight is that by computing hash values for the pattern and each possible substring of the text, we can quickly eliminate positions where the pattern cannot match. Only when hash values match do we perform expensive character-by-character verification.

2.2 Core Implementation
The implementation consists of four main methods:

search() - Main algorithm orchestrator that:

Validates input parameters

Computes initial hash values

Slides the window through the text

Manages match verification and result collection

calculateHash() - Computes polynomial rolling hash using:

Base 256 for extended ASCII character support

Prime modulus 101 to prevent overflow and reduce collisions

Horner's method for efficient computation

recalculateHash() - Implements the rolling hash property:

Removes the contribution of the outgoing character

Adds the contribution of the incoming character

Maintains constant-time hash updates

verifyMatch() - Handles hash collisions by:

Performing character-by-character comparison

Ensuring genuine pattern matches

Preventing false positives from hash collisions

2.3 Key Design Decisions
Hash Function Parameters:

Base 256: Chosen to accommodate extended ASCII characters

Prime 101: Selected as a moderate-sized prime to balance collision resistance and computational efficiency

File-Based Testing: The implementation reads test cases from external files, making it easy to modify test scenarios without code changes and demonstrating practical I/O integration.

3. Testing Methodology and Results
3.1 Testing Strategy
Three test cases of varying lengths were used to observe algorithm behavior under different conditions:

Short String (11 characters): Tests basic functionality

Medium String (65 characters): Tests multiple pattern occurrences

Long String (193 characters): Tests performance with substantial input

3.2 Test Results
Short String Test:

Text: "hello world"

Pattern: "world"

Result: Pattern found at position [6]

Observation: Immediate execution with correct result

Medium String Test:

Text: "The quick brown fox jumps over the lazy dog then goes to the park"

Pattern: "the"

Result: Pattern found at positions [31, 44, 57]

Observation: Successfully handled multiple occurrences and case sensitivity

Long String Test:

Text: Technical paragraph about string algorithms (193 characters)

Pattern: "algorithm"

Result: Pattern found at positions [17, 78]

Observation: Maintained efficient performance with longer text

3.3 Performance Observations
The algorithm demonstrated consistent performance across all test cases:

Short texts: Near-instantaneous results

Medium texts: Efficient handling of multiple matches

Long texts: No noticeable performance degradation

The case-sensitive nature of the implementation was confirmed through testing, as the algorithm correctly distinguished between "The" and "the" in the medium string test.

4. Complexity Analysis
4.1 Time Complexity
Best/Average Case: O(n + m)

Pattern hash calculation: O(m)

First window hash calculation: O(m)

Remaining (n-m) windows: O(n-m) with O(1) rolling hash updates

Total: O(m + m + n - m) = O(n + m)

Worst Case: O(n × m)

Occurs when hash collisions happen frequently

Requires O(m) character verification for O(n) positions

Rare with proper prime selection and good hash distribution

The average case complexity makes Rabin-Karp particularly suitable for scenarios where the pattern length is reasonable and hash collisions are infrequent.

4.2 Space Complexity
O(1) Auxiliary Space

Storage for hash values: O(1)

Storage for indices and loop counters: O(1)

Result list: O(k) where k is number of matches (not counted in auxiliary space)

The algorithm is memory-efficient as it only requires constant extra space beyond the input strings and result storage.

4.3 Practical Considerations
Hash Collisions: The use of a polynomial rolling hash with prime modulus significantly reduces collision probability. In practice, collisions are rare, making the average case behavior most relevant.

Memory Efficiency: The O(1) space complexity makes the algorithm suitable for memory-constrained environments and large text processing.

5. Conclusion
5.1 Implementation Success
The Rabin-Karp algorithm was successfully implemented with all required features:

Correct pattern matching across various string lengths

Efficient rolling hash computation

Proper collision handling

Comprehensive testing methodology

5.2 Algorithm Strengths
Efficiency: The O(n + m) average case complexity provides significant advantages over naive O(n × m) approaches for most practical scenarios.

Flexibility: The algorithm can be easily extended for multiple pattern searches by storing pattern hashes in a set or hash table.

Simplicity: While mathematically sophisticated, the implementation remains conceptually straightforward and maintainable.

5.3 Limitations and Considerations
Worst-Case Performance: Although rare, the O(n × m) worst-case scenario should be considered for applications where adversarial inputs are possible.

Case Sensitivity: The current implementation is case-sensitive, which may not be desirable for all applications. This could be modified by normalizing case during hash computation.

Unicode Support: The base-256 hash function works well for ASCII and extended ASCII, but may require modification for full Unicode support.

5.4 Future Enhancements
Potential improvements include:

Multiple pattern search capability

Case-insensitive matching option

Optimized prime selection based on input size

Parallel processing for very large texts

The Rabin-Karp algorithm remains a valuable tool in the string searching toolkit, particularly for educational purposes and applications where its specific strengths align with requirements.