/** [+5]
 * [Problem Name]
 * Leetcode 1262 — Greatest Sum Divisible by Three
 *
 * PROBLEM STATEMENT:
 * You are given an integer array nums. You must find the maximum possible sum
 * of a subsequence such that the sum is divisible by 3.
 *
 * You may either include or skip each number, and you want the best possible
 * sum that gives remainder 0 when divided by 3.
 *
 * EXAMPLE:
 * Input:
 *   nums = {3, 6, 5, 1, 8}
 *
 * Possible sums divisible by 3:
 * - 3 + 6 + 5 + 1 + 8 = 23 (not divisible)
 * - 3 + 6 + 1 + 8 = 18 ✔
 * - 6 + 5 + 1 + 8 = 20 (not divisible)
 * - Max valid sum = 18
 *
 * Output:
 *   MAX SUM DIVISIBLE BY 3 : 18
 *
 * EXPLANATION:
 * The DP table dp[i][r] stores: the maximum sum using first i elements
 * having remainder r (0, 1, or 2) when divided by 3.
 *
 * dp[i][0] → best sum divisible by 3  
 * dp[i][1] → best sum giving remainder 1  
 * dp[i][2] → best sum giving remainder 2
 *
 * Steps:
 * 1. Initialize dp with very small values (negative infinity).
 * 2. dp[0][0] = 0 (sum 0 is divisible by 3).
 * 3. For each number nums[i]:
 *      For each remainder group j:
 *         newRemainder = (j + nums[i]) % 3
 *         We choose the best of:
 *            - not taking nums[i] → dp[i][newRemainder]
 *            - taking nums[i] → dp[i][j] + nums[i]
 *
 * The dp table printed shows how values evolve for each remainder state.
 *
 * FINAL ANSWER:
 *   dp[n][0] → best total sum divisible by 3
 *
 * CONSTRAINTS:
 * - 1 ≤ nums.length ≤ 10^4
 * - 1 ≤ nums[i] ≤ 10^4
 *
 * APPROACH:
 * - Step 1: Initialize dp table (size n+1 × 3)
 * - Step 2: Process each number and update dp remainders
 * - Step 3: Return dp[n][0] as the final result
 *
 * ALGORITHM TYPE:
 * Dynamic Programming (Remainder-based DP)
 *
 * TIME COMPLEXITY: O(n * 3) = O(n)
 * - For every number, we update 3 remainder states.
 *
 * SPACE COMPLEXITY: O(n * 3)
 * - dp table of size (n+1) × 3
 */

import java.util.Arrays;

public class OneThusandTwoHundredSixtyTwo {
    public static void print(long dp[][]){
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<dp[i].length; j++){
                System.out.print(dp[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static int maxSumDivThree(int[] nums) {
        
    }

    public static void main(String[] args) {
        int[] nums = {3, 6, 5, 1, 8};

        int result = maxSumDivThree(nums);
        System.out.println("MAX SUM DIVISIBLE BY 3 : " + result);
    }
}

/**
 * [Problem Name]
 * Leetcode 1262 — Greatest Sum Divisible by Three
 *
 * PROBLEM STATEMENT:
 * You are given an integer array nums. You must find the maximum possible sum
 * of a subsequence such that the sum is divisible by 3.
 *
 * You may either include or skip each number, and you want the best possible
 * sum that gives remainder 0 when divided by 3.
 *
 * EXAMPLE:
 * Input:
 *   nums = {3, 6, 5, 1, 8}
 *
 * Possible sums divisible by 3:
 * - 3 + 6 + 5 + 1 + 8 = 23 (not divisible)
 * - 3 + 6 + 1 + 8 = 18 ✔
 * - 6 + 5 + 1 + 8 = 20 (not divisible)
 * - Max valid sum = 18
 *
 * Output:
 *   MAX SUM DIVISIBLE BY 3 : 18
 *
 * EXPLANATION:
 * The DP table dp[i][r] stores: the maximum sum using first i elements
 * having remainder r (0, 1, or 2) when divided by 3.
 *
 * dp[i][0] → best sum divisible by 3  
 * dp[i][1] → best sum giving remainder 1  
 * dp[i][2] → best sum giving remainder 2
 *
 * Steps:
 * 1. Initialize dp with very small values (negative infinity).
 * 2. dp[0][0] = 0 (sum 0 is divisible by 3).
 * 3. For each number nums[i]:
 *      For each remainder group j:
 *         newRemainder = (j + nums[i]) % 3
 *         We choose the best of:
 *            - not taking nums[i] → dp[i][newRemainder]
 *            - taking nums[i] → dp[i][j] + nums[i]
 *
 * The dp table printed shows how values evolve for each remainder state.
 *
 * FINAL ANSWER:
 *   dp[n][0] → best total sum divisible by 3
 *
 * CONSTRAINTS:
 * - 1 ≤ nums.length ≤ 10^4
 * - 1 ≤ nums[i] ≤ 10^4
 *
 * APPROACH:
 * - Step 1: Initialize dp table (size n+1 × 3)
 * - Step 2: Process each number and update dp remainders
 * - Step 3: Return dp[n][0] as the final result
 *
 * ALGORITHM TYPE:
 * Dynamic Programming (Remainder-based DP)
 *
 * TIME COMPLEXITY: O(n * 3) = O(n)
 * - For every number, we update 3 remainder states.
 *
 * SPACE COMPLEXITY: O(n * 3)
 * - dp table of size (n+1) × 3
 */

// import java.util.Arrays;

// public class OneThusandTwoHundredSixtyTwo {
//     public static void print(long dp[][]){
//         for(int i=0; i<dp.length; i++){
//             for(int j=0; j<dp[i].length; j++){
//                 System.out.print(dp[i][j]+" ");
//             }
//             System.out.println();
//         }
//         System.out.println();
//     }

//     public static int maxSumDivThree(int[] nums) {
//         int n = nums.length;
//         int k = 3; // Possible remainders: 0,1,2
//         long[][] dp = new long[n + 1][k];

//         // Initialize dp with negative infinity
//         for (int i = 0; i <= n; i++) {
//             Arrays.fill(dp[i], Integer.MIN_VALUE);
//         }

//         // Base case
//         dp[0][0] = 0;

//         // DP transitions
//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < k; j++) {
//                 int newRemainder = (j + nums[i]) % k;

//                 // Choose max: either take current number or skip
//                 dp[i + 1][newRemainder] = Math.max(dp[i][newRemainder], dp[i][j] + nums[i]);
//             }
//         }
//         print(dp);

//         // Final answer: max sum divisible by 3
//         return (int) dp[n][0];
//     }

//     public static void main(String[] args) {
//         int[] nums = {3, 6, 5, 1, 8};

//         int result = maxSumDivThree(nums);
//         System.out.println("MAX SUM DIVISIBLE BY 3 : " + result);
//     }
// }