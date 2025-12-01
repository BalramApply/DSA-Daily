/** []
 * PROBLEM NAME: LeetCode 2141 – Maximum Running Time of N Computers
 *
 * PROBLEM STATEMENT:
 * You are given N computers and a list of battery capacities.
 * All computers must run simultaneously for the *same* amount of time.
 * You may split battery power across computers, but a battery can power
 * only one computer at a time.
 *
 * Find the **maximum equal running time** for all N computers.
 *
 * EXAMPLE:
 * Input:
 * n = 2
 * batteries = [3, 3, 3]
 *
 * Output:
 * 4
 *
 * Explanation:
 * Total battery = 3 + 3 + 3 = 9
 * To run 2 computers for X time → requires 2×X power.
 * Maximum X such that 2X ≤ 9 is X = 4.
 *
 * CONSTRAINTS:
 * - 1 ≤ n ≤ 10^5
 * - 1 ≤ batteries[i] ≤ 10^9
 * - Large input → must use binary search or greedy logic.
 * - Cannot assign a fractional battery, but can use multiple batteries per computer.
 *
 * APPROACH:
 * - Step 1: Compute total sum of battery power.
 * - Step 2: Binary search on answer (running time):
 *        low = 1
 *        high = totalPower / n
 * - Step 3: For each mid (candidate time), check if:
 *        sum(min(battery, mid)) ≥ mid * n
 *   If YES → we can run for mid time → try bigger time
 *   If NO → reduce time using binary search
 *
 * ALGORITHM TYPE:
 * Binary Search on Answer + Greedy Contribution Sum
 *
 * TIME COMPLEXITY: O(n log(totalPower))
 * - For each binary search step, we iterate through all batteries.
 *
 * SPACE COMPLEXITY: O(1)
 * - No extra arrays or data structures used.
 */

import java.util.*;

public class TwoThusandOneHundredFortyOne {

    public static long maxRunTime(int n, int[] batteries) {
        
    }

    private static boolean canRun(long time, int n, int[] batteries) {
       
    }

    // ==== Hard-coded LeetCode input ====
    public static void main(String[] args) {

        int n = 2;
        int[] batteries = {3, 3, 3};

        long result = maxRunTime(n, batteries);
        System.out.println(result); // Expected: 4
    }
}

/**
 * PROBLEM NAME: LeetCode 2141 – Maximum Running Time of N Computers
 *
 * PROBLEM STATEMENT:
 * You are given N computers and a list of battery capacities.
 * All computers must run simultaneously for the *same* amount of time.
 * You may split battery power across computers, but a battery can power
 * only one computer at a time.
 *
 * Find the **maximum equal running time** for all N computers.
 *
 * EXAMPLE:
 * Input:
 * n = 2
 * batteries = [3, 3, 3]
 *
 * Output:
 * 4
 *
 * Explanation:
 * Total battery = 3 + 3 + 3 = 9
 * To run 2 computers for X time → requires 2×X power.
 * Maximum X such that 2X ≤ 9 is X = 4.
 *
 * CONSTRAINTS:
 * - 1 ≤ n ≤ 10^5
 * - 1 ≤ batteries[i] ≤ 10^9
 * - Large input → must use binary search or greedy logic.
 * - Cannot assign a fractional battery, but can use multiple batteries per computer.
 *
 * APPROACH:
 * - Step 1: Compute total sum of battery power.
 * - Step 2: Binary search on answer (running time):
 *        low = 1
 *        high = totalPower / n
 * - Step 3: For each mid (candidate time), check if:
 *        sum(min(battery, mid)) ≥ mid * n
 *   If YES → we can run for mid time → try bigger time
 *   If NO → reduce time using binary search
 *
 * ALGORITHM TYPE:
 * Binary Search on Answer + Greedy Contribution Sum
 *
 * TIME COMPLEXITY: O(n log(totalPower))
 * - For each binary search step, we iterate through all batteries.
 *
 * SPACE COMPLEXITY: O(1)
 * - No extra arrays or data structures used.
 */

// import java.util.*;

// public class TwoThusandOneHundredFortyOne {

//     public static long maxRunTime(int n, int[] batteries) {
//         long sum = 0;
//         for (int b : batteries) sum += b;

//         long low = 1, high = sum / n, ans = 0;

//         while (low <= high) {
//             long mid = low + (high - low) / 2;

//             if (canRun(mid, n, batteries)) {
//                 ans = mid;
//                 low = mid + 1;  // try bigger time
//             } else {
//                 high = mid - 1; // try smaller time
//             }
//         }
//         return ans;
//     }

//     private static boolean canRun(long time, int n, int[] batteries) {
//         long total = 0;
//         for (int b : batteries) {
//             total += Math.min(b, time);
//         }
//         return total >= time * n;
//     }

//     // ==== Hard-coded LeetCode input ====
//     public static void main(String[] args) {

//         int n = 2;
//         int[] batteries = {3, 3, 3};

//         long result = maxRunTime(n, batteries);
//         System.out.println(result); // Expected: 4
//     }
// }