/** [+9]
 * [Problem Name]
 * LEETCODE 757. Set Intersection Size At Least Two
 *
 * PROBLEM STATEMENT:
 * Given a list of intervals, select the minimum number of integers such that **each interval contains at least two of these integers**.
 *
 * EXAMPLE:
 * Input: [[1,3],[3,7],[8,9]]
 * Output: 5
 * Explanation:
 * - One valid selection: {2,3,6,7,8}
 * - Each interval contains at least 2 numbers from the selected set.
 *
 * CONSTRAINTS:
 * - 1 <= intervals.length <= 10^5
 * - 0 <= intervals[i][0] < intervals[i][1] <= 10^5
 * - Intervals may overlap or be disjoint.
 *
 * APPROACH:
 * - Step 1: Sort intervals by end ascending; if ends are equal, sort start descending.
 * - Step 2: Initialize two variables `a` and `b` to track the last two selected numbers.
 * - Step 3: Iterate through intervals:
 *      - If both `a` and `b` are inside current interval → continue.
 *      - If both are outside → select last two numbers of interval → result += 2.
 *      - If only one is outside → select the end of interval → result += 1.
 * - Step 4: Return the total count `result`.
 *
 * ALGORITHM TYPE:
 * Greedy + Sorting
 *
 * TIME COMPLEXITY: O(n log n)
 * - Sorting takes O(n log n), iterating intervals takes O(n)
 *
 * SPACE COMPLEXITY: O(1)
 * - Only a few variables are used, no extra data structures.
 */

import java.util.*;

public class SevenHundredFiftySeven {

    // Original solution method
    public static int intersectionSizeTwo(int[][] intervals) {
        
    }

    public static void main(String[] args) {
        // Sample input
        int[][] intervals = {
                { 1, 3 },
                { 3, 7 },
                { 8, 9 },
        };

        int ans = intersectionSizeTwo(intervals);
        System.out.println("SET INTERSECTION SIZE AT LEAST TWO : " + ans);
    }
}

/**
 * [Problem Name]
 * LEETCODE 757. Set Intersection Size At Least Two
 *
 * PROBLEM STATEMENT:
 * Given a list of intervals, select the minimum number of integers such that
 * **each interval contains at least two of these integers**.
 *
 * EXAMPLE:
 * Input: [[1,3],[3,7],[8,9]]
 * Output: 5
 * Explanation:
 * - One valid selection: {2,3,6,7,8}
 * - Each interval contains at least 2 numbers from the selected set.
 *
 * CONSTRAINTS:
 * - 1 <= intervals.length <= 10^5
 * - 0 <= intervals[i][0] < intervals[i][1] <= 10^5
 * - Intervals may overlap or be disjoint.
 *
 * APPROACH:
 * - Step 1: Sort intervals by end ascending; if ends are equal, sort start
 * descending.
 * - Step 2: Initialize two variables `a` and `b` to track the last two selected
 * numbers.
 * - Step 3: Iterate through intervals:
 * - If both `a` and `b` are inside current interval → continue.
 * - If both are outside → select last two numbers of interval → result += 2.
 * - If only one is outside → select the end of interval → result += 1.
 * - Step 4: Return the total count `result`.
 *
 * ALGORITHM TYPE:
 * Greedy + Sorting
 *
 * TIME COMPLEXITY: O(n log n)
 * - Sorting takes O(n log n), iterating intervals takes O(n)
 *
 * SPACE COMPLEXITY: O(1)
 * - Only a few variables are used, no extra data structures.
 */
// import java.util.*;

// public class SevenHundredFiftySeven {

// // Original solution method
// public static int intersectionSizeTwo(int[][] intervals) {
// // Sort intervals: end ascending, start descending
// Arrays.sort(intervals, (a, b) ->
// a[1] == b[1] ? b[0] - a[0] : a[1] - b[1]
// );

// int a = -1, b = -1; // last two selected values
// int result = 0;

// for (int[] interval : intervals) {
// int start = interval[0], end = interval[1];

// // Case: both a and b already inside
// if (a >= start && b <= end) continue;

// // Case 2: both are outside → add 2 values
// if (b < start) {
// a = end - 1;
// b = end;
// result += 2;
// }
// else {
// // only a is outside → add 1 value
// a = b;
// b = end;
// result += 1;
// }
// }

// return result;
// }

// public static void main(String[] args) {
// // Sample input
// int[][] intervals = {
// {1, 3},
// {3, 7},
// {8, 9},
// };

// int ans = intersectionSizeTwo(intervals);
// System.out.println("SET INTERSECTION SIZE AT LEAST TWO : " + ans);
// }
// }