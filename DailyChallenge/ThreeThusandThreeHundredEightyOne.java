/** [+3]
 * [Problem Name] Maximum Subarray Sum With Length Divisible by k (LeetCode 3381)
 *
 * PROBLEM STATEMENT:
 * You are given an integer array nums and an integer k.
 * Your task is to find the maximum possible sum of any subarray whose length is divisible by k.
 * If no such subarray exists, return the smallest possible long value (or handle accordingly).
 *
 * EXAMPLE:
 * Input:
 * nums = [-5, 1, 2, -3, 4]
 * k = 2
 *
 * Valid subarrays of even length:
 * [-5,1]   → -4
 * [1,2]    → 3
 * [2,-3]   → -1
 * [-3,4]   → 1
 * [-5,1,2,-3]   → -5
 * [1,2,-3,4]    → 4  (max)
 *
 * Output: 4
 *
 * CONSTRAINTS:
 * - 1 ≤ nums.length ≤ 200000
 * - -10⁹ ≤ nums[i] ≤ 10⁹
 * - 1 ≤ k ≤ nums.length
 * - Length of chosen subarray must be divisible by k.
 *
 * APPROACH:
 * - Step 1: Maintain a running prefix sum.
 * - Step 2: A subarray [l..r] has length divisible by k ⟺ (r+1 % k) == (l % k).
 * - Step 3: For each modulo class 0..k-1, keep the minimum prefix sum seen so far.
 * - Step 4: For each new prefix, compute:
 *           candidate = currentPrefix - minPrefix[mod]
 *           update maximum answer.
 * - Step 5: Update the minPrefix array with the smallest prefix sum for this modulo class.
 *
 * ALGORITHM TYPE:
 * Prefix Sum + Modular Grouping (Optimized)
 *
 * TIME COMPLEXITY: O(n)
 * - Single pass through the array.
 *
 * SPACE COMPLEXITY: O(k)
 * - Stores minimum prefix sum for each modulo class.
 */
import java.util.Arrays;
public class ThreeThusandThreeHundredEightyOne {
    public static long maxSubarraySum(int[] nums, int k) {
       
    }

    // Main method for VS Code execution
    public static void main(String[] args) {

        // Example input — you can modify for testing
        int[] nums = {-5,1,2,-3,4};
        int k = 2;

        long result = maxSubarraySum(nums, k);

        System.out.println("MAXIMUM SUBARRAY SUM WITH LENGTH DIVISIBLE BY "+k+" : " + result);
    }
}

/**
 * [Problem Name] Maximum Subarray Sum With Length Divisible by k (LeetCode 3381)
 *
 * PROBLEM STATEMENT:
 * You are given an integer array nums and an integer k.
 * Your task is to find the maximum possible sum of any subarray whose length is divisible by k.
 * If no such subarray exists, return the smallest possible long value (or handle accordingly).
 *
 * EXAMPLE:
 * Input:
 * nums = [-5, 1, 2, -3, 4]
 * k = 2
 *
 * Valid subarrays of even length:
 * [-5,1]   → -4
 * [1,2]    → 3
 * [2,-3]   → -1
 * [-3,4]   → 1
 * [-5,1,2,-3]   → -5
 * [1,2,-3,4]    → 4  (max)
 *
 * Output: 4
 *
 * CONSTRAINTS:
 * - 1 ≤ nums.length ≤ 200000
 * - -10⁹ ≤ nums[i] ≤ 10⁹
 * - 1 ≤ k ≤ nums.length
 * - Length of chosen subarray must be divisible by k.
 *
 * APPROACH:
 * - Step 1: Maintain a running prefix sum.
 * - Step 2: A subarray [l..r] has length divisible by k ⟺ (r+1 % k) == (l % k).
 * - Step 3: For each modulo class 0..k-1, keep the minimum prefix sum seen so far.
 * - Step 4: For each new prefix, compute:
 *           candidate = currentPrefix - minPrefix[mod]
 *           update maximum answer.
 * - Step 5: Update the minPrefix array with the smallest prefix sum for this modulo class.
 *
 * ALGORITHM TYPE:
 * Prefix Sum + Modular Grouping (Optimized)
 *
 * TIME COMPLEXITY: O(n)
 * - Single pass through the array.
 *
 * SPACE COMPLEXITY: O(k)
 * - Stores minimum prefix sum for each modulo class.
 */

// public class ThreeThusandThreeHundredEightyOne {
//     public static long maxSubarraySum(int[] nums, int k) {
//         // minPrefix[mod] stores the smallest prefix sum for indices having (i+1)%k == mod
//         long[] minPrefix = new long[k]; // running prefix sum
//         final long INF = Long.MAX_VALUE;

//         for (int i = 0; i < k; i++)
//             minPrefix[i] = INF;
//         minPrefix[0] = 0;

//         long prefix = 0;
//         long answer = Long.MIN_VALUE;

//         for (int i = 0; i < nums.length; i++) {
//             prefix += nums[i]; // update prefix sum

//             // Subarray length divisible by k means: (r+1)%k == l%k
//             // Here i is r, so r+1 = i+1
//             int mod = (i + 1) % k;

//             if (minPrefix[mod] != INF) {
//                 answer = Math.max(answer, prefix - minPrefix[mod]);
//             }

//             minPrefix[mod] = Math.min(minPrefix[mod], prefix);
//         }

//         return answer;
//     }

//     // Main method for VS Code execution
//     public static void main(String[] args) {

//         // Example input — you can modify for testing
//         int[] nums = {-5,1,2,-3,4};
//         int k = 2;

//         long result = maxSubarraySum(nums, k);

//         System.out.println("MAXIMUM SUBARRAY SUM WITH LENGTH DIVISIBLE BY "+k+" : " + result);
//     }
// }