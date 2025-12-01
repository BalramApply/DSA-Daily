/** [+1]
 * PROBLEM NAME: LeetCode 1590 – Make Sum Divisible by P
 *
 * PROBLEM STATEMENT:
 * Given an array nums and an integer p, remove the smallest subarray such that
 * the remaining sum becomes divisible by p.
 * Return the minimum length of such a subarray, or -1 if impossible.
 *
 * EXAMPLE:
 * Input:
 * nums = [6, 3, 5, 2], p = 9
 * Output:
 * 2
 * Explanation:
 * Total sum = 6 + 3 + 5 + 2 = 16 → 16 % 9 = 7 (need to remove remainder 7)
 * The subarray [5, 2] produces remainder 7 → remove length 2 → valid.
 *
 * CONSTRAINTS:
 * - 1 ≤ nums.length ≤ 10^5
 * - 1 ≤ nums[i], p ≤ 10^9
 * - Removing entire array is NOT allowed (must leave some elements).
 * - Use modulo arithmetic to avoid overflow.
 *
 * APPROACH:
 * - Step 1: Calculate total sum % p → this is remainder needed to remove.
 * - Step 2: If remainder = 0 → already divisible → answer = 0.
 * - Step 3: Use prefix sums modulo p + HashMap:
 *      • Store prefix % p and their index.
 *      • For each index i:
 *          - Compute prefix % p
 *          - Find a previous prefix that satisfies:
 *                (prefix[i] - need + p) % p = prefix[j]
 *          - Update the minimum subarray length i - j
 * - Step 4: If no valid subarray found → return -1.
 *
 * ALGORITHM TYPE:
 * Prefix Sum + HashMap (Optimized)
 *
 * TIME COMPLEXITY: O(n)
 * - One pass over nums with O(1) map operations.
 *
 * SPACE COMPLEXITY: O(n)
 * - HashMap stores prefix remainders.
 */

import java.util.*;

public class OneThusandFiveHundredNinety {

    public static int minSubarray(int[] nums, int p) {
      
    }

    // ===== Main method for VS Code =====
    public static void main(String[] args) {

        // Example LeetCode Input
        int[] nums = { 6, 3, 5, 2 };
        int p = 9;

        int result = minSubarray(nums, p);

        System.out.println("MAKE SUM DIVISIBLE BY " +p+" : "+ result);
    }
}

/**
 * PROBLEM NAME: LeetCode 1590 – Make Sum Divisible by P
 *
 * PROBLEM STATEMENT:
 * Given an array nums and an integer p, remove the smallest subarray such that
 * the remaining sum becomes divisible by p.
 * Return the minimum length of such a subarray, or -1 if impossible.
 *
 * EXAMPLE:
 * Input:
 * nums = [6, 3, 5, 2], p = 9
 * Output:
 * 2
 * Explanation:
 * Total sum = 6 + 3 + 5 + 2 = 16 → 16 % 9 = 7 (need to remove remainder 7)
 * The subarray [5, 2] produces remainder 7 → remove length 2 → valid.
 *
 * CONSTRAINTS:
 * - 1 ≤ nums.length ≤ 10^5
 * - 1 ≤ nums[i], p ≤ 10^9
 * - Removing entire array is NOT allowed (must leave some elements).
 * - Use modulo arithmetic to avoid overflow.
 *
 * APPROACH:
 * - Step 1: Calculate total sum % p → this is remainder needed to remove.
 * - Step 2: If remainder = 0 → already divisible → answer = 0.
 * - Step 3: Use prefix sums modulo p + HashMap:
 *      • Store prefix % p and their index.
 *      • For each index i:
 *          - Compute prefix % p
 *          - Find a previous prefix that satisfies:
 *                (prefix[i] - need + p) % p = prefix[j]
 *          - Update the minimum subarray length i - j
 * - Step 4: If no valid subarray found → return -1.
 *
 * ALGORITHM TYPE:
 * Prefix Sum + HashMap (Optimized)
 *
 * TIME COMPLEXITY: O(n)
 * - One pass over nums with O(1) map operations.
 *
 * SPACE COMPLEXITY: O(n)
 * - HashMap stores prefix remainders.
 */

// import java.util.*;

// public class OneThusandFiveHundredNinety {

//     public static int minSubarray(int[] nums, int p) {
//         long total = 0;
//         for (int num : nums)
//             total += num;

//         int need = (int) (total % p);
//         if (need == 0)
//             return 0; // Already divisible

//         HashMap<Integer, Integer> map = new HashMap<>();
//         map.put(0, -1);

//         long prefix = 0;
//         int ans = nums.length;

//         for (int i = 0; i < nums.length; i++) {
//             prefix = (prefix + nums[i]) % p;

//             int target = (int) ((prefix - need + p) % p);

//             if (map.containsKey(target)) {
//                 ans = Math.min(ans, i - map.get(target));
//             }

//             map.put((int) prefix, i);
//         }

//         return ans == nums.length ? -1 : ans;
//     }

//     // ===== Main method for VS Code =====
//     public static void main(String[] args) {

//         // Example LeetCode Input
//         int[] nums = { 6, 3, 5, 2 };
//         int p = 9;

//         int result = minSubarray(nums, p);

//         System.out.println("MAKE SUM DIVISIBLE BY " +p+" : "+ result);
//     }
// }