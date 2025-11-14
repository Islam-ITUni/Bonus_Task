import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.FileReader;

/**
 * Rabin-Karp Algorithm Implementation
 *
 * This class implements the Rabin-Karp string searching algorithm which uses
 * hashing to efficiently find patterns in text. The main advantage is that it
 * can avoid checking every possible position in the text by using a rolling hash.
 */
public class RabinKarp {

    // Prime number for modulus operation - prevents integer overflow and reduces hash collisions
    private static final int PRIME = 101;
    // Base for polynomial hash - 256 covers extended ASCII characters
    private static final int BASE = 256;

    /**
     * Main search method that implements the Rabin-Karp algorithm
     *
     * WORKFLOW:
     * 1. Check for edge cases (pattern longer than text or empty pattern)
     * 2. Calculate initial hash values for pattern and first text window
     * 3. Precompute the highest power value for rolling hash
     * 4. Slide through the text comparing hash values
     * 5. When hashes match, verify character-by-character
     * 6. Return all found positions
     */
    public static List<Integer> search(String text, String pattern) {
        List<Integer> occurrences = new ArrayList<>();
        int n = text.length();
        int m = pattern.length();

        // LOGIC: If pattern is longer than text or empty, no matches possible
        if (m > n || m == 0) {
            return occurrences;
        }

        // STEP 1: Calculate initial hash values
        // We compute the polynomial hash for both pattern and first text window
        long patternHash = calculateHash(pattern, m);
        long textHash = calculateHash(text, m);

        // STEP 2: Precompute highestPower = BASE^(m-1) % PRIME
        // This is used to efficiently remove the leftmost character when sliding window
        long highestPower = 1;
        for (int i = 0; i < m - 1; i++) {
            highestPower = (highestPower * BASE) % PRIME;
        }

        // STEP 3: Slide the pattern over the text
        // We check each possible starting position for the pattern
        for (int i = 0; i <= n - m; i++) {
            // STEP 4: Compare hash values - if they match, we might have found the pattern
            if (patternHash == textHash) {
                // STEP 5: Verify actual characters to handle hash collisions
                // Different strings can have same hash, so we need to check characters
                if (verifyMatch(text, pattern, i)) {
                    occurrences.add(i); // Found a valid match
                }
            }

            // STEP 6: Calculate hash for next window using rolling hash
            // Only if we're not at the last possible position
            if (i < n - m) {
                textHash = recalculateHash(text, i, textHash, m, highestPower);
            }
        }

        return occurrences;
    }

    /**
     * Calculates the polynomial rolling hash for a string
     *
     * LOGIC:
     * Uses Horner's method: hash = (hash * BASE + current_char) % PRIME
     * This creates a fingerprint of the string that we can compare efficiently
     */
    private static long calculateHash(String str, int length) {
        long hash = 0;
        for (int i = 0; i < length; i++) {
            // Multiply current hash by BASE (shifts existing values left)
            // Add new character's value
            // Use modulus to prevent overflow and keep hash manageable
            hash = (hash * BASE + str.charAt(i)) % PRIME;
        }
        return hash;
    }

    /**
     * Efficiently updates the hash when moving to the next window
     *
     * WORKFLOW:
     * 1. Remove the contribution of the outgoing character (leftmost)
     * 2. Multiply by BASE to shift all remaining characters left
     * 3. Add the new incoming character (rightmost)
     * 4. Adjust for negative values
     *
     * This is the "rolling" part of the algorithm - O(1) hash updates
     */
    private static long recalculateHash(String text, int oldIndex, long oldHash,
                                        int patternLength, long highestPower) {
        // Remove leftmost character's contribution: oldHash - char * BASE^(m-1)
        long newHash = oldHash - text.charAt(oldIndex) * highestPower;

        // Shift all characters left and add new character
        newHash = (newHash * BASE + text.charAt(oldIndex + patternLength)) % PRIME;

        // Handle negative values from modulus operation
        if (newHash < 0) {
            newHash += PRIME;
        }

        return newHash;
    }

    /**
     * Verifies actual character match when hashes are equal
     *
     * LOGIC:
     * Hash collisions can occur where different strings have same hash.
     * This method ensures we found the actual pattern, not just a string with same hash.
     * This is why worst-case complexity is O(n*m) - if many collisions occur.
     */
    private static boolean verifyMatch(String text, String pattern, int start) {
        // Compare each character in pattern with corresponding text character
        for (int i = 0; i < pattern.length(); i++) {
            if (text.charAt(start + i) != pattern.charAt(i)) {
                return false; // Not a real match - hash collision occurred
            }
        }
        return true; // All characters match - genuine pattern found
    }

    /**
     * Main method - testing workflow
     *
     * LOGIC:
     * 1. Test with short string to verify basic functionality
     * 2. Test with medium string to check multiple occurrences
     * 3. Test with long string to observe performance
     */
    public static void main(String[] args) {
        System.out.println("Rabin-Karp Algorithm - Testing from Samples Folder");
        System.out.println("==================================================\n");

        // Test different string lengths to observe algorithm behavior
        testFromFile("samples/short_test.txt", "SHORT STRING");
        testFromFile("samples/medium_test.txt", "MEDIUM STRING");
        testFromFile("samples/long_test.txt", "LONG STRING");
    }

    /**
     * Reads test cases from files and runs the algorithm
     *
     * WORKFLOW:
     * 1. Read text and pattern from file
     * 2. Display test information
     * 3. Run Rabin-Karp search
     * 4. Display results
     * 5. Handle file errors gracefully
     */
    private static void testFromFile(String filename, String testName) {
        try {
            // Read input from file - first line is text, second is pattern
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String text = reader.readLine();
            String pattern = reader.readLine();
            reader.close();

            // Display test case details
            System.out.println("TEST: " + testName);
            System.out.println("Text: \"" + text + "\"");
            System.out.println("Pattern: \"" + pattern + "\"");
            System.out.println("Text length: " + text.length() + " characters");

            // Execute the Rabin-Karp algorithm
            List<Integer> result = search(text, pattern);

            // Display the search results
            System.out.println("Found at indices: " + result);
            System.out.println();

        } catch (Exception e) {
            // Error handling for file operations
            System.out.println("Error reading file: " + filename);
            System.out.println();
        }
    }
}