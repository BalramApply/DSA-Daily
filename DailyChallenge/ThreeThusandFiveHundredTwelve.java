/** [+2]
 * LeetCode 3512 — Minimum Operations to Make Array Sum Divisible by K
 *
 * PROBLEM STATEMENT:
 * You are given an integer array nums and an integer k.
 * In one operation, you may choose any element and replace it with any integer.
 * Your goal is to make the sum of the array divisible by k using the minimum number of operations.
 * Return the minimum number of operations required.
 *
 * EXAMPLE:
 * Input:
 * nums = [3, 9, 7], k = 5
 * Output:
 * 4
 * Explanation:
 * Sum = 3 + 9 + 7 = 19 → 19 % 5 = 4
 * We need to fix the remainder (4). Changing any one element can fix the sum,
 * so minimum operations = 1.
 *
 * CONSTRAINTS:
 * - 1 <= nums.length <= 10^5
 * - 1 <= nums[i], k <= 10^9
 * - Values may be large, but only the sum mod k matters.
 * - Edge case: when sum % k == 0 → answer is 0.
 *
 * APPROACH:
 * - Step 1: Compute the total sum of the array.
 * - Step 2: Compute remainder = sum % k.
 * - Step 3: If remainder = 0 → already divisible → return 0.
 * - Step 4: Otherwise, one element change can always fix the sum → return remainder.
 *
 * ALGORITHM TYPE:
 * - Simple arithmetic / greedy observation.
 *
 * TIME COMPLEXITY: O(n)
 * - We loop through the array once to compute sum.
 *
 * SPACE COMPLEXITY: O(1)
 * - Only integer variables are used; no extra data structures.
 */

public class ThreeThusandFiveHundredTwelve {

        public static int minOperations(int[] nums, int k) {
           
        }

    public static void main(String[] args) {

        // ==== Hard-coded LeetCode input ====
        int[] nums = {3,9,7};
        int k = 5;
        // ====================================

        int ans = minOperations(nums, k);

        System.out.println("MINIMUM OPERATIONS TO MAKE ARRAY SUM DIVISIBLE BY "+k+" : "+ans);
    }
}

/**
 * LeetCode 3512 — Minimum Operations to Make Array Sum Divisible by K
 *
 * PROBLEM STATEMENT:
 * You are given an integer array nums and an integer k.
 * In one operation, you may choose any element and replace it with any integer.
 * Your goal is to make the sum of the array divisible by k using the minimum number of operations.
 * Return the minimum number of operations required.
 *
 * EXAMPLE:
 * Input:
 * nums = [3, 9, 7], k = 5
 * Output:
 * 4
 * Explanation:
 * Sum = 3 + 9 + 7 = 19 → 19 % 5 = 4
 * We need to fix the remainder (4). Changing any one element can fix the sum,
 * so minimum operations = 1.
 *
 * CONSTRAINTS:
 * - 1 <= nums.length <= 10^5
 * - 1 <= nums[i], k <= 10^9
 * - Values may be large, but only the sum mod k matters.
 * - Edge case: when sum % k == 0 → answer is 0.
 *
 * APPROACH:
 * - Step 1: Compute the total sum of the array.
 * - Step 2: Compute remainder = sum % k.
 * - Step 3: If remainder = 0 → already divisible → return 0.
 * - Step 4: Otherwise, one element change can always fix the sum → return remainder.
 *
 * ALGORITHM TYPE:
 * - Simple arithmetic / greedy observation.
 *
 * TIME COMPLEXITY: O(n)
 * - We loop through the array once to compute sum.
 *
 * SPACE COMPLEXITY: O(1)
 * - Only integer variables are used; no extra data structures.
 */

// public class ThreeThusandFiveHundredTwelve {

//         public static int minOperations(int[] nums, int k) {
//             int sum = 0;
//             for (int num : nums) sum += num;
//             return sum % k;
//         }

//     public static void main(String[] args) {

//         // ==== Hard-coded LeetCode input ====
//         int[] nums = {3,9,7};
//         int k = 5;
//         // ====================================

//         int ans = minOperations(nums, k);

//         System.out.println("MINIMUM OPERATIONS TO MAKE ARRAY SUM DIVISIBLE BY "+k+" : "+ans);
//     }
// }