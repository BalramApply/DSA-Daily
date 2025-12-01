/** [+10]
 * [Problem Name]
 * LeetCode 3234 – Count the Number of Substrings With Dominant Ones
 *
 * PROBLEM STATEMENT:
 * You are given a binary string `s`. A substring is considered *dominant* when:
 *
 *      count_ones ≥ (count_zeroes × count_zeroes)
 *
 * i.e., the number of ones must be at least the square of the number of zeroes.
 *
 * The task is to return how many substrings of `s` satisfy this dominant condition.
 *
 * EXAMPLE:
 * Input:  s = "101101"
 * Output: 16
 *
 * Explanation:
 * For each substring, we compare:
 *     cnt1 ≥ (cnt0²)
 * The solution uses jump-pointers and DP to avoid checking all O(n²) substrings.
 *
 * CONSTRAINTS:
 * - 1 ≤ s.length ≤ 100000
 * - s consists only of '0' and '1'
 * - Brute force O(n²) will time out → needs optimized approach
 *
 * APPROACH:
 * - Step 1: Precompute a dp[] array:
 *           dp[i] = index of previous '0' before position i.
 *           This helps us quickly jump between zero positions.
 *
 * - Step 2: For each ending index i, move backwards through zeros using dp[].
 *           Let cnt0 be number of zeros in the window, increasing each jump.
 *
 * - Step 3: Compute count of ones:
 *               cnt1 = (i - dp[j]) - cnt0
 *
 * - Step 4: Check dominant condition:
 *               cnt1 ≥ cnt0²
 *
 * - Step 5: Add valid substrings using optimized formula:
 *               res += min(length, cnt1 - cnt0² + 1)
 *
 * ALGORITHM TYPE:
 * DP + jump pointers + mathematical pruning (optimized substring checking)
 *
 * TIME COMPLEXITY: O(n √n)
 * - cnt0 grows, but loop stops when cnt0² > n, so at most √n iterations for each i.
 *
 * SPACE COMPLEXITY: O(n)
 * - dp[] stores previous zero indices.
 */

import java.util.Arrays;

public class ThreeThusandTwoHundredThirtyFour {

    public static void print(int dp[]) {
        for (int i = 0; i < dp.length; i++) {
            System.out.print(dp[i] + " ");
        }
        System.out.println();
    }

    public static int numberOfSubstrings(String s) {
        int n=s.length();
        int dp[]=new int[n+1];
        Arrays.fill(dp, -1);

        for(int i=0; i<n; i++){
            if (i==0 || s.charAt(i-1)=='0') {
                dp[i+1]=i;
            }else{
                dp[i+1] = dp[i];
            }
        }
        print(dp);

        int res=0;
        for(int i=1; i<=n; i++){
            int cnt0=(s.charAt(i-1)=='0') ? 1 : 0;
            int j=i;

            while (j > 0 && cnt0*cnt0 <=n) {
                int cnt1=(i-dp[j])-cnt0;

                if (cnt0*cnt0 <= cnt1) {
                    res += Math.min(j-dp[j], cnt1-cnt0*cnt0+1);
                }
                j=dp[j];
                cnt0++;
            }
        }
        return res;
    }

    // Main method to run in VS Code
    public static void main(String[] args) {

        String s = "101101";
        int ans = numberOfSubstrings(s);

        System.out.println("NUMBER OF SUBSTRINGS WITH DOMINANT ONES : " + ans);
    }
}
/**
 * [Problem Name]
 * LeetCode 3234 – Count the Number of Substrings With Dominant Ones
 *
 * PROBLEM STATEMENT:
 * You are given a binary string `s`. A substring is considered *dominant* when:
 *
 * count_ones ≥ (count_zeroes × count_zeroes)
 *
 * i.e., the number of ones must be at least the square of the number of zeroes.
 *
 * The task is to return how many substrings of `s` satisfy this dominant
 * condition.
 *
 * EXAMPLE:
 * Input: s = "101101"
 * Output: 16
 *
 * Explanation:
 * For each substring, we compare:
 * cnt1 ≥ (cnt0²)
 * The solution uses jump-pointers and DP to avoid checking all O(n²)
 * substrings.
 *
 * CONSTRAINTS:
 * - 1 ≤ s.length ≤ 100000
 * - s consists only of '0' and '1'
 * - Brute force O(n²) will time out → needs optimized approach
 *
 * APPROACH:
 * - Step 1: Precompute a dp[] array:
 * dp[i] = index of previous '0' before position i.
 * This helps us quickly jump between zero positions.
 *
 * - Step 2: For each ending index i, move backwards through zeros using dp[].
 * Let cnt0 be number of zeros in the window, increasing each jump.
 *
 * - Step 3: Compute count of ones:
 * cnt1 = (i - dp[j]) - cnt0
 *
 * - Step 4: Check dominant condition:
 * cnt1 ≥ cnt0²
 *
 * - Step 5: Add valid substrings using optimized formula:
 * res += min(length, cnt1 - cnt0² + 1)
 *
 * ALGORITHM TYPE:
 * DP + jump pointers + mathematical pruning (optimized substring checking)
 *
 * TIME COMPLEXITY: O(n √n)
 * - cnt0 grows, but loop stops when cnt0² > n, so at most √n iterations for
 * each i.
 *
 * SPACE COMPLEXITY: O(n)
 * - dp[] stores previous zero indices.
 */

// import java.util.Arrays;

// public class ThreeThusandTwoHundredThirtyFour {

//     // Utility function to print the dp array (for debugging)
//     public static void print(int dp[]) {
//         for (int i = 0; i < dp.length; i++) {
//             System.out.print(dp[i] + " ");
//         }
//         System.out.println();
//     }

//     // Function to count substrings where ones are dominant: (#1 >= (#0)^2)
//     public static int numberOfSubstrings(String s) {
//         int n = s.length();

//         // dp[i] stores the nearest index to the left such that
//         // s[i...j] has continuous 1s except when encountering 0
//         // dp helps jump across segments instead of checking each index
//         int[] dp = new int[n + 1];
//         Arrays.fill(dp, -1);

//         // Fill dp array
//         // If previous character is '0', dp[i+1] = i
//         // Otherwise continue the previous segment dp[i]
//         for (int i = 0; i < n; i++) {
//             if (i == 0 || s.charAt(i - 1) == '0')
//                 dp[i + 1] = i; // start a new segment
//             else
//                 dp[i + 1] = dp[i]; // continue previous segment
//         }

//         int res = 0; // total valid substrings

//         // Iterate over each ending index i (1-indexed for dp array)
//         for (int i = 1; i <= n; i++) {

//             // cnt0 = number of zeros, starting with character at i-1
//             int cnt0 = (s.charAt(i - 1) == '0') ? 1 : 0;

//             int j = i; // j moves backward using dp jumps

//             // Loop backward while zeros squared is within bounds
//             while (j > 0 && cnt0 * cnt0 <= n) {

//                 // Count ones = length - zeros
//                 // (i - dp[j]) = total characters in this block
//                 int cnt1 = (i - dp[j]) - cnt0;

//                 // Check condition: ones >= zeros^2
//                 if (cnt0 * cnt0 <= cnt1) {
//                     // Add valid substrings count
//                     // Math.min ensures the valid range doesn't exceed limits
//                     res += Math.min(j - dp[j], cnt1 - cnt0 * cnt0 + 1);
//                 }

//                 // Jump to left using dp
//                 j = dp[j];

//                 // Increase zero count for next iteration
//                 cnt0++;
//             }
//         }
//         return res; // return total count
//     }

//     // Main method to run the code in VS Code
//     public static void main(String[] args) {

//         String s = "101101";

//         // Call the substring counting function
//         int ans = numberOfSubstrings(s);

//         // Print the result
//         System.out.println("NUMBER OF SUBSTRINGS WITH DOMINANT ONES : " + ans);
//     }
// }
