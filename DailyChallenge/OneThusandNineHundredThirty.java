/** [+1]
 * [Problem Name]
 * LEETCODE 1930. Unique Length-3 Palindromic Subsequences
 *
 * PROBLEM STATEMENT:
 * You are given a string s. Your task is to count how many **unique palindromic subsequences**
 * of length 3 exist in the string.
 * 
 * A palindromic subsequence of length 3 must be in the form:
 *      x _ x
 * where the first and last characters are the same, and the middle character can be anything.
 *
 * EXAMPLE:
 * Input: "aabca"
 * Output: 3
 * Explanation:
 * Valid palindromic subsequences are:
 * - "aba"  (a _ a)
 * - "aaa"  (a _ a)
 * - "aca"  (a _ a)
 * Only unique subsequences by characters count, not by index positions.
 *
 * CONSTRAINTS:
 * - 3 ≤ s.length ≤ 100000
 * - s contains lowercase English letters
 *
 * APPROACH:
 * - Step 1: Track the first and last occurrence of each character ('a' to 'z').
 * - Step 2: For each character c:
 *      - It can serve as the outer characters of palindrome if last[c] - first[c] ≥ 2.
 * - Step 3: Count the unique characters between first[c] and last[c].
 *      - These characters act as the middle character of the palindrome.
 * - Step 4: Sum counts for all characters.
 *
 * ALGORITHM TYPE:
 * Prefix-suffix scanning + Counting (Optimized)
 *
 * TIME COMPLEXITY: O(26 * n) → O(n)
 * - For each of the 26 letters, we scan only the substring between its first and last occurrence.
 *
 * SPACE COMPLEXITY: O(26)
 * - Arrays for first, last, and a temporary boolean array.
 */

import java.util.Arrays;

public class OneThusandNineHundredThirty {
    
    public static int countPalindromicSubsequence(String s) {
        
    }

    public static void main(String[] args) {
        // Example test
        String s = "aabca";
        int ans = countPalindromicSubsequence(s);

        System.out.println("STRINGS : " + s);
        System.out.println("UNIQUE LENGTH-3 PALINDROMIC SUBSEQUENCES : " + ans);
    }
}

/**
 * [Problem Name]
 * LEETCODE 1930. Unique Length-3 Palindromic Subsequences
 *
 * PROBLEM STATEMENT:
 * You are given a string s. Your task is to count how many **unique palindromic subsequences**
 * of length 3 exist in the string.
 * 
 * A palindromic subsequence of length 3 must be in the form:
 *      x _ x
 * where the first and last characters are the same, and the middle character can be anything.
 *
 * EXAMPLE:
 * Input: "aabca"
 * Output: 3
 * Explanation:
 * Valid palindromic subsequences are:
 * - "aba"  (a _ a)
 * - "aaa"  (a _ a)
 * - "aca"  (a _ a)
 * Only unique subsequences by characters count, not by index positions.
 *
 * CONSTRAINTS:
 * - 3 ≤ s.length ≤ 100000
 * - s contains lowercase English letters
 *
 * APPROACH:
 * - Step 1: Track the first and last occurrence of each character ('a' to 'z').
 * - Step 2: For each character c:
 *      - It can serve as the outer characters of palindrome if last[c] - first[c] ≥ 2.
 * - Step 3: Count the unique characters between first[c] and last[c].
 *      - These characters act as the middle character of the palindrome.
 * - Step 4: Sum counts for all characters.
 *
 * ALGORITHM TYPE:
 * Prefix-suffix scanning + Counting (Optimized)
 *
 * TIME COMPLEXITY: O(26 * n) → O(n)
 * - For each of the 26 letters, we scan only the substring between its first and last occurrence.
 *
 * SPACE COMPLEXITY: O(26)
 * - Arrays for first, last, and a temporary boolean array.
 */

// import java.util.Arrays;

// public class OneThusandNineHundredThirty {
    
//     public static int countPalindromicSubsequence(String s) {
//         int n = s.length();
//         int[] first = new int[26];
//         int[] last = new int[26];

//         Arrays.fill(first, -1);

//         // Record first and last occurrence
//         for (int i = 0; i < n; i++) {
//             int c = s.charAt(i) - 'a';
//             if (first[c] == -1) first[c] = i;
//             last[c] = i;
//         }

//         int result = 0;

//         // For each character 'a' to 'z'
//         for (int c = 0; c < 26; c++) {
//             if (first[c] != -1 && last[c] - first[c] >= 2) {
//                 boolean[] used = new boolean[26];

//                 // Count unique characters between first[c] + 1 and last[c] - 1
//                 for (int i = first[c] + 1; i < last[c]; i++) {
//                     used[s.charAt(i) - 'a'] = true;
//                 }

//                 // Each unique middle character makes a unique palindrome
//                 for (boolean x : used) {
//                     if (x) result++;
//                 }
//             }
//         }

//         return result;
//     }

//     public static void main(String[] args) {
//         // Example test
//         String s = "aabca";
//         int ans = countPalindromicSubsequence(s);

//         System.out.println("STRINGS : " + s);
//         System.out.println("UNIQUE LENGTH-3 PALINDROMIC SUBSEQUENCES : " + ans);
//     }
// }