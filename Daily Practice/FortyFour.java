/** [+2]
 * PROBLEM NAME: Sum of N Natural Numbers
 *
 * PROBLEM STATEMENT:
 * Write a Java program that takes an integer N from the user and
 * prints the sum of the first N natural numbers.
 *
 * EXAMPLE:
 * Input:
 * 5
 * Output:
 * sum is: 15
 * Explanation:
 * 1 + 2 + 3 + 4 + 5 = 15
 *
 * CONSTRAINTS:
 * - N should be a positive integer (N ≥ 1)
 * - Natural numbers start from 1
 * - If N = 1 → sum = 1
 * - If N = 0 or negative, sum is logically 0 (but user should enter valid N)
 *
 * APPROACH:
 * - Step 1: Take input N from user
 * - Step 2: Initialize counter i = 1 and sum = 0
 * - Step 3: Run while loop until i ≤ N
 * - Step 4: Add each number (i) to sum
 * - Step 5: Increment i by 1
 * - Step 6: Print the final sum
 *
 * ALGORITHM TYPE:
 * Iteration (While Loop)
 *
 * TIME COMPLEXITY: O(n)
 * - Loop runs from 1 to N
 *
 * SPACE COMPLEXITY: O(1)
 * - Only uses variables n, i, and sum
 */

import java.util.Scanner;

public class FortyFour {
    public static void main(String args[]){
        
        System.out.println("ENTER THE NATURAL NUMBER : ");
        
        System.out.print("SUM OF "+n+"NATURAL NUMBER IS : "+sum);
    }
}

/**
 * PROBLEM NAME: Sum of N Natural Numbers
 *
 * PROBLEM STATEMENT:
 * Write a Java program that takes an integer N from the user and
 * prints the sum of the first N natural numbers.
 *
 * EXAMPLE:
 * Input:
 * 5
 * Output:
 * sum is: 15
 * Explanation:
 * 1 + 2 + 3 + 4 + 5 = 15
 *
 * CONSTRAINTS:
 * - N should be a positive integer (N ≥ 1)
 * - Natural numbers start from 1
 * - If N = 1 → sum = 1
 * - If N = 0 or negative, sum is logically 0 (but user should enter valid N)
 *
 * APPROACH:
 * - Step 1: Take input N from user
 * - Step 2: Initialize counter i = 1 and sum = 0
 * - Step 3: Run while loop until i ≤ N
 * - Step 4: Add each number (i) to sum
 * - Step 5: Increment i by 1
 * - Step 6: Print the final sum
 *
 * ALGORITHM TYPE:
 * Iteration (While Loop)
 *
 * TIME COMPLEXITY: O(n)
 * - Loop runs from 1 to N
 *
 * SPACE COMPLEXITY: O(1)
 * - Only uses variables n, i, and sum
 */

// import java.util.Scanner;

// public class FortyFour {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int i = 1;
//         int sum = 0;
//         while(i <= n){
//             sum += i; 
//             i++;
//         }
//         System.out.print("SUM OF "+n+"NATURAL NUMBER IS : "+sum);
//     }
// }