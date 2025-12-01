/** [+10]
 * [LeetCode 1437 — Check If All 1's Are at Least Length K Places Away]
 *
 * PROBLEM STATEMENT:
 * You are given a binary array `nums` and an integer `k`.  
 * Return true if every pair of consecutive 1's in the array has at least `k` zeros between them.
 *
 * EXAMPLE:
 * Input:
 * nums = [1,0,0,0,1,0,0,1], k = 2
 * Output:
 * true
 * Explanation:
 * - Between index 0 and 4 → exactly 3 zeros → OK  
 * - Between index 4 and 7 → exactly 2 zeros → OK  
 * All gaps ≥ k → true
 *
 * CONSTRAINTS:
 * - 1 ≤ nums.length ≤ 10^5
 * - nums[i] is either 0 or 1
 * - k ≥ 0
 * - Handle cases where no 1 exists or only one 1 exists
 *
 * APPROACH:
 * - Step 1: Keep track of the index of the previous 1 using a variable `last`.
 * - Step 2: When a new 1 is found, check if the gap between current and previous 1 is < k.
 * - Step 3: If any gap is smaller than k → return false; otherwise update `last`.
 *
 * ALGORITHM TYPE:
 * Single-pass traversal / Greedy checking
 *
 * TIME COMPLEXITY: O(n)
 * - We traverse the array once.
 *
 * SPACE COMPLEXITY: O(1)
 * - Only one variable `last` is used.
 */

import java.util.*;

public class OneThusandFourHundredThirtySeven {

    public static boolean kLengthApart(int[] nums, int k) {
        
    }

    // Run in VS Code
    public static void main(String[] args) {
        int[] nums = { 1, 0, 0, 0, 1, 0, 0, 1 };
        int k = 2;

        boolean result = kLengthApart(nums, k);
        System.out.println("ALL 1'S ARE AT LEAST LENGTH K PLACES AWAY : " + result); // Output: true
    }
}

/**
 * [LeetCode 1437 — Check If All 1's Are at Least Length K Places Away]
 *
 * PROBLEM STATEMENT:
 * You are given a binary array `nums` and an integer `k`.
 * Return true if every pair of consecutive 1's in the array has at least `k`
 * zeros between them.
 *
 * EXAMPLE:
 * Input:
 * nums = [1,0,0,0,1,0,0,1], k = 2
 * Output:
 * true
 * Explanation:
 * - Between index 0 and 4 → exactly 3 zeros → OK
 * - Between index 4 and 7 → exactly 2 zeros → OK
 * All gaps ≥ k → true
 *
 * CONSTRAINTS:
 * - 1 ≤ nums.length ≤ 10^5
 * - nums[i] is either 0 or 1
 * - k ≥ 0
 * - Handle cases where no 1 exists or only one 1 exists
 *
 * APPROACH:
 * - Step 1: Keep track of the index of the previous 1 using a variable `last`.
 * - Step 2: When a new 1 is found, check if the gap between current and
 * previous 1 is < k.
 * - Step 3: If any gap is smaller than k → return false; otherwise update
 * `last`.
 *
 * ALGORITHM TYPE:
 * Single-pass traversal / Greedy checking
 *
 * TIME COMPLEXITY: O(n)
 * - We traverse the array once.
 *
 * SPACE COMPLEXITY: O(1)
 * - Only one variable `last` is used.
 */

// import java.util.*;

// public class OneThusandFourHundredThirtySeven {

//     public static boolean kLengthApart(int[] nums, int k) {
//         int last = -1; // store last index of 1

//         for (int i = 0; i < nums.length; i++) {
//             if (nums[i] == 1) {
//                 if (last != -1 && i - last - 1 < k) {
//                     return false;
//                 }
//                 last = i;
//             }
//         }
//         return true;
//     }

//     // Run in VS Code
//     public static void main(String[] args) {
//         int[] nums = { 1, 0, 0, 0, 1, 0, 0, 1 };
//         int k = 2;

//         boolean result = kLengthApart(nums, k);
//         System.out.println("ALL 1'S ARE AT LEAST LENGTH K PLACES AWAY : " + result);
//     }
// }