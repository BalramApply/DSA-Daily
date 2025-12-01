/** [+1]
 * PROBLEM NAME: Reverse of a Given Number (10899)
 *
 * PROBLEM STATEMENT:
 * Write a Java program to reverse a given number.  
 * Example: If the input is 1234, the output should be 4321.
 *
 * EXAMPLE:
 * Input:
 * 1234
 * Output:
 * 4321
 *
 * CONSTRAINTS:
 * - Number should be a positive integer.
 * - Continue extracting digits until the number becomes zero.
 *
 * APPROACH:
 * - Step 1: Extract the last digit using n % 10.
 * - Step 2: Print the extracted digit.
 * - Step 3: Remove the last digit using n = n / 10.
 * - Step 4: Repeat until n becomes 0.
 *
 * ALGORITHM TYPE:
 * Iteration (Digit Extraction Using While Loop)
 *
 * TIME COMPLEXITY: O(d)
 * - d = number of digits in the number.
 *
 * SPACE COMPLEXITY: O(1)
 * - Only a few integer variables are used.
 */

public class FortyEight {
    public static void main (String args[]){
        int n=1234;

        
    }
}

/**
 * PROBLEM NAME: Reverse of a Given Number (10899)
 *
 * PROBLEM STATEMENT:
 * Write a Java program to reverse a given number.  
 * Example: If the input is 1234, the output should be 4321.
 *
 * EXAMPLE:
 * Input:
 * 1234
 * Output:
 * 4321
 *
 * CONSTRAINTS:
 * - Number should be a positive integer.
 * - Continue extracting digits until the number becomes zero.
 *
 * APPROACH:
 * - Step 1: Extract the last digit using n % 10.
 * - Step 2: Print the extracted digit.
 * - Step 3: Remove the last digit using n = n / 10.
 * - Step 4: Repeat until n becomes 0.
 *
 * ALGORITHM TYPE:
 * Iteration (Digit Extraction Using While Loop)
 *
 * TIME COMPLEXITY: O(d)
 * - d = number of digits in the number.
 *
 * SPACE COMPLEXITY: O(1)
 * - Only a few integer variables are used.
 */

// public class FortyEight {
//     public static void main (String args[]){
//         int n = 1234;
//         while(n > 0){
//             int last = n%10;
//             System.out.print(last);
//             n = n/10;
//         }
//     }
// }