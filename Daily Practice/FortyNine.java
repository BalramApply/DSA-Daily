/** []
 * PROBLEM NAME: Reverse the Number
 *
 * PROBLEM STATEMENT:
 * Write a Java program to reverse a given integer number.
 * The digits of the number should be reversed and printed as output.
 *
 * EXAMPLE:
 * Input:
 * 2783
 * Output:
 * 3872
 *
 * Explanation:
 * Reverse digits one by one:
 * 2783 → last digit 3 → rev = 3
 * 278 → last digit 8 → rev = 38
 * 27 → last digit 7 → rev = 387
 * 2 → last digit 2 → rev = 3872
 *
 * CONSTRAINTS:
 * - Number must be a positive integer.
 * - Keep extracting digits until n becomes zero.
 *
 * APPROACH:
 * - Step 1: Initialize rev = 0.
 * - Step 2: Extract last digit using n % 10.
 * - Step 3: Append digit to reversed number using rev = rev * 10 + lastDigit.
 * - Step 4: Remove last digit using n = n / 10.
 * - Step 5: Repeat until n becomes 0.
 *
 * ALGORITHM TYPE:
 * Iteration (Digit extraction using while loop)
 *
 * TIME COMPLEXITY: O(d)
 * - d = number of digits in the number.
 *
 * SPACE COMPLEXITY: O(1)
 * - Only two integer variables used (rev, n).
 */

public class FortyNine {
    public static void main(String args[]){
        int n = 2783;
    }
}

/**
 * PROBLEM NAME: Reverse the Number
 *
 * PROBLEM STATEMENT:
 * Write a Java program to reverse a given integer number.
 * The digits of the number should be reversed and printed as output.
 *
 * EXAMPLE:
 * Input:
 * 2783
 * Output:
 * 3872
 *
 * Explanation:
 * Reverse digits one by one:
 * 2783 → last digit 3 → rev = 3
 * 278 → last digit 8 → rev = 38
 * 27 → last digit 7 → rev = 387
 * 2 → last digit 2 → rev = 3872
 *
 * CONSTRAINTS:
 * - Number must be a positive integer.
 * - Keep extracting digits until n becomes zero.
 *
 * APPROACH:
 * - Step 1: Initialize rev = 0.
 * - Step 2: Extract last digit using n % 10.
 * - Step 3: Append digit to reversed number using rev = rev * 10 + lastDigit.
 * - Step 4: Remove last digit using n = n / 10.
 * - Step 5: Repeat until n becomes 0.
 *
 * ALGORITHM TYPE:
 * Iteration (Digit extraction using while loop)
 *
 * TIME COMPLEXITY: O(d)
 * - d = number of digits in the number.
 *
 * SPACE COMPLEXITY: O(1)
 * - Only two integer variables used (rev, n).
 */

// public class FortyNine {
//     public static void main(String args[]){
//         int rev = 0;
//         int n = 2783;
//         while(n > 0){
//             int lastDigit = n%10;
//             rev = (rev*10)+lastDigit;
//             n /= 10;
//         }
//         System.out.println(rev);
//     }
// }
