/** [+10]
 * [Problem Name]
 * LeetCode 1513 – Number of Substrings With Only 1s
 *
 * PROBLEM STATEMENT:
 * Given a binary string `s`, count the total number of substrings that contain
 * only consecutive '1's. The answer must be returned modulo 1,000,000,007.
 *
 * A sequence of k consecutive '1's contributes:
 * k * (k + 1) / 2
 * valid substrings.
 *
 * EXAMPLE:
 * Input: s = "0110111"
 * Output: 9
 *
 * Explanation:
 * Consecutive 1-blocks:
 * - "11" → 3 substrings
 * - "111" → 6 substrings
 * Total = 9
 *
 * CONSTRAINTS:
 * - 1 ≤ s.length ≤ 100,000
 * - s[i] ∈ {'0', '1'}
 *
 * APPROACH:
 * - Step 1: Traverse through the string.
 * - Step 2: Count the length of each block of consecutive '1's.
 * - Step 3: When a '0' appears, add the contribution:
 * count * (count + 1) / 2
 * and reset the counter.
 * - Step 4: After the loop ends, add the last block contribution.
 *
 * ALGORITHM TYPE:
 * Sliding window / counting consecutive ones
 *
 * TIME COMPLEXITY: O(n)
 * - We scan the string once.
 *
 * SPACE COMPLEXITY: O(1)
 * - Only constant variables used.
 */

public class oneThusandFiveHundredThirteen {
    // LeetCode function
    public static int numSub(String s) {
        
    }

    public static void main(String[] args) {
        String s = "0110111";

        System.out.println("NUMBER OF SUBSTRING WITH ONLY 1s : "+numSub(s));
    }
}

/**
 * [Problem Name]
 * LeetCode 1513 – Number of Substrings With Only 1s
 *
 * PROBLEM STATEMENT:
 * Given a binary string `s`, count the total number of substrings that contain
 * only consecutive '1's. The answer must be returned modulo 1,000,000,007.
 *
 * A sequence of k consecutive '1's contributes:
 * k * (k + 1) / 2
 * valid substrings.
 *
 * EXAMPLE:
 * Input: s = "0110111"
 * Output: 9
 *
 * Explanation:
 * Consecutive 1-blocks:
 * - "11" → 3 substrings
 * - "111" → 6 substrings
 * Total = 9
 *
 * CONSTRAINTS:
 * - 1 ≤ s.length ≤ 100,000
 * - s[i] ∈ {'0', '1'}
 *
 * APPROACH:
 * - Step 1: Traverse through the string.
 * - Step 2: Count the length of each block of consecutive '1's.
 * - Step 3: When a '0' appears, add the contribution:
 * count * (count + 1) / 2
 * and reset the counter.
 * - Step 4: After the loop ends, add the last block contribution.
 *
 * ALGORITHM TYPE:
 * Sliding window / counting consecutive ones
 *
 * TIME COMPLEXITY: O(n)
 * - We scan the string once.
 *
 * SPACE COMPLEXITY: O(1)
 * - Only constant variables used.
 */

// public class oneThusandFiveHundredThirteen {
//     // LeetCode function
//     public static int numSub(String s) {
//         long count = 0, ans = 0;
//         long mod = 1000000007;

//         for (char c : s.toCharArray()) {
//             if (c == '1') {
//                 count++;
//             } else {
//                 ans = (ans + (count * (count + 1) / 2)) % mod;
//                 count = 0;
//             }
//         }

//         ans = (ans + (count * (count + 1) / 2)) % mod;

//         return (int) ans;
//     }

//     public static void main(String[] args) {
//         String s = "0110111";

//         System.out.println("NUMBER OF SUBSTRING WITH ONLY 1s : "+numSub(s));
//     }
// }