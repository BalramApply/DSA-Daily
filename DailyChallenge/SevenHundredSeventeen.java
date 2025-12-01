/** [+10]
 * [LEETCODE 717 — 1-BIT AND 2-BIT CHARACTERS]
 *
 * PROBLEM STATEMENT:
 * You are given a binary array `bits` representing characters in an encoding scheme:
 * - 0 → represents a 1-bit character
 * - 10 or 11 → represents a 2-bit character
 * You must determine whether the last character in the array is a 1-bit character.
 *
 * EXAMPLE:
 * Input: bits = [1, 0, 0]
 * Output: true
 * Explanation:
 * - bits[0] = 1 → so (1,0) is a 2-bit character → skip index 0 and 1
 * - Now at index 2 → value = 0 → a 1-bit character
 * Last character is 1-bit → true
 *
 * CONSTRAINTS:
 * - 1 ≤ bits.length ≤ 1000
 * - bits[i] is either 0 or 1
 * - Encoding always valid (no invalid sequences)
 *
 * APPROACH:
 * - Step 1: Iterate from left to right using pointer `i`.
 * - Step 2: If bits[i] == 1 → skip next index (2-bit character).
 * - Step 3: If bits[i] == 0 → move one step (1-bit character).
 * - Step 4: At the end, check if pointer stops exactly at the last index.
 *
 * ALGORITHM TYPE:
 * Greedy traversal / Linear scan
 *
 * TIME COMPLEXITY: O(n)
 * - Pointer moves through the array once.
 *
 * SPACE COMPLEXITY: O(1)
 * - No extra data structures used.
 */

import java.util.*;

public class SevenHundredSeventeen {

    // LeetCode function
    public static boolean isOneBitCharacter(int[] bits) {
        
    }

    // Driver code for VS Code
    public static void main(String[] args) {
        int[] bits = { 1, 0, 0 };

        boolean result = isOneBitCharacter(bits);

        System.out.println("IS LAST CHARACTER 1 - BIT : " + result);
    }
}

/**
 * [LEETCODE 717 — 1-BIT AND 2-BIT CHARACTERS]
 *
 * PROBLEM STATEMENT:
 * You are given a binary array `bits` representing characters in an encoding
 * scheme:
 * - 0 → represents a 1-bit character
 * - 10 or 11 → represents a 2-bit character
 * You must determine whether the last character in the array is a 1-bit
 * character.
 *
 * EXAMPLE:n-1
 * Input: bits = [1, 0, 0]
 * Output: true
 * Explanation:
 * - bits[0] = 1 → so (1,0) is a 2-bit character → skip index 0 and 1
 * - Now at index 2 → value = 0 → a 1-bit character
 * Last character is 1-bit → true
 *
 * CONSTRAINTS:
 * - 1 ≤ bits.length ≤ 1000
 * - bits[i] is either 0 or 1
 * - Encoding always valid (no invalid sequences)
 *
 * APPROACH:
 * - Step 1: Iterate from left to right using pointer `i`.
 * - Step 2: If bits[i] == 1 → skip next index (2-bit character).
 * - Step 3: If bits[i] == 0 → move one step (1-bit character).
 * - Step 4: At the end, check if pointer stops exactly at the last index.
 *
 * ALGORITHM TYPE:
 * Greedy traversal / Linear scan
 *
 * TIME COMPLEXITY: O(n)
 * - Pointer moves through the array once.
 *
 * SPACE COMPLEXITY: O(1)
 * - No extra data structures used.
 */

// import java.util.*;

// public class SevenHundredSeventeen {

//     // LeetCode function
//     public static boolean isOneBitCharacter(int[] bits) {
//         int i = 0;
//         int n = bits.length;

//         while (i < n - 1) {
//             if (bits[i] == 1) {
//                 i += 2; // skip 2-bit character
//             } else {
//                 i += 1; // skip 1-bit character
//             }
//         }
//         return i == n - 1; // last is 1-bit
//     }

//     // Driver code for VS Code
//     public static void main(String[] args) {
//         int[] bits = { 1, 0, 0 };

//         boolean result = isOneBitCharacter(bits);

//         System.out.println("IS LAST CHARACTER 1 - BIT : " + result);
//     }
// }
