/** [+2]
 * [Problem Name]
 * Leetcode 3190 — Find Minimum Operations to Make All Elements Divisible by Three
 *
 * PROBLEM STATEMENT:
 * You are given an integer array nums.
 * In one operation, you can either add 1 or subtract 1 from any element.
 * Your task is to find the minimum number of operations required so that
 * every element in the array becomes divisible by 3.
 *
 * EXAMPLE:
 * Input:
 *   nums = {1, 2, 3, 4}
 *
 * Step-by-step:
 * - For 1 → remainder 1 (not divisible by 3) → 1 operation needed
 * - For 2 → remainder 2 (not divisible by 3) → 1 operation needed
 * - For 3 → remainder 0 → already divisible → 0 operations needed
 * - For 4 → remainder 1 (4 % 3 = 1) → 1 operation needed
 *
 * Total operations = 1 + 1 + 0 + 1 = 3
 *
 * Output:
 *   MINIMUM OPERATIONS : 3
 *
 * CONSTRAINTS:
 * - 1 ≤ nums.length ≤ 100
 * - 0 ≤ nums[i] ≤ 10^5
 * - Only +1 or -1 allowed per operation
 *
 * APPROACH:
 * - Step 1: Loop through each element in the array.
 * - Step 2: Compute remainder r = x % 3.
 * - Step 3: If r != 0, it requires exactly 1 operation
 *           because:
 *             If r = 1 → subtract 1
 *             If r = 2 → add 1
 * - Step 4: Count all such elements and return the total operations.
 *
 * ALGORITHM TYPE:
 * Greedy + Modulo Arithmetic
 *
 * TIME COMPLEXITY: O(n)
 * - We scan the array once.
 *
 * SPACE COMPLEXITY: O(1)
 * - Only a few integer variables used.
 */

import java.util.*;

public class ThreeThusandOneHundredNinety {

    public static int minimumOperations(int[] nums) {
        
    }

    public static void main(String[] args) {
        // sample input
        int[] nums = {1, 2, 3, 4};

        int result = minimumOperations(nums);
        System.out.println("MINIMUM OPERATIONS : " + result);
    }
}
/**
 * [Problem Name]
 * Leetcode 3190 — Find Minimum Operations to Make All Elements Divisible by Three
 *
 * PROBLEM STATEMENT:
 * You are given an integer array nums.
 * In one operation, you can either add 1 or subtract 1 from any element.
 * Your task is to find the minimum number of operations required so that
 * every element in the array becomes divisible by 3.
 *
 * EXAMPLE:
 * Input:
 *   nums = {1, 2, 3, 4}
 *
 * Step-by-step:
 * - For 1 → remainder 1 (not divisible by 3) → 1 operation needed
 * - For 2 → remainder 2 (not divisible by 3) → 1 operation needed
 * - For 3 → remainder 0 → already divisible → 0 operations needed
 * - For 4 → remainder 1 (4 % 3 = 1) → 1 operation needed
 *
 * Total operations = 1 + 1 + 0 + 1 = 3
 *
 * Output:
 *   MINIMUM OPERATIONS : 3
 *
 * CONSTRAINTS:
 * - 1 ≤ nums.length ≤ 100
 * - 0 ≤ nums[i] ≤ 10^5
 * - Only +1 or -1 allowed per operation
 *
 * APPROACH:
 * - Step 1: Loop through each element in the array.
 * - Step 2: Compute remainder r = x % 3.
 * - Step 3: If r != 0, it requires exactly 1 operation
 *           because:
 *             If r = 1 → subtract 1
 *             If r = 2 → add 1
 * - Step 4: Count all such elements and return the total operations.
 *
 * ALGORITHM TYPE:
 * Greedy + Modulo Arithmetic
 *
 * TIME COMPLEXITY: O(n)
 * - We scan the array once.
 *
 * SPACE COMPLEXITY: O(1)
 * - Only a few integer variables used.
 */

// import java.util.*;

// public class ThreeThusandOneHundredNinety {

//     public static int minimumOperations(int[] nums) {
//         int ops = 0;

//         for (int x : nums) {
//             int r = x % 3;
//             if (r != 0) ops += 1;   // +1 or -1 (both cost 1 operation)
//         }

//         return ops;
//     }

//     public static void main(String[] args) {
//         // sample input
//         int[] nums = {1, 2, 3, 4};

//         int result = minimumOperations(nums);
//         System.out.println("MINIMUM OPERATIONS : " + result);
//     }
// }