/** []
 * PROBLEM NAME: Enter Multiple of 10
 *
 * PROBLEM STATEMENT:
 * Write a Java program that repeatedly asks the user to enter a number.
 * The loop should continue until the user enters a number that is a
 * multiple of 10. When such a number is entered, the loop should stop.
 *
 * EXAMPLE:
 * Input:
 * 5 → prints 5
 * 23 → prints 23
 * 40 → loop stops (because 40 is a multiple of 10)
 *
 * CONSTRAINTS:
 * - User can enter any integer.
 * - Loop must stop only when n % 10 == 0.
 *
 * APPROACH:
 * - Step 1: Use a do-while loop to continuously take input.
 * - Step 2: Read number from user.
 * - Step 3: Check if the number is divisible by 10.
 * - Step 4: If yes → break the loop.
 * - Step 5: Otherwise print the number and continue.
 *
 * ALGORITHM TYPE:
 * Iteration + Condition-Based Loop Termination
 *
 * TIME COMPLEXITY: O(k)
 * - k = number of user inputs until a multiple of 10 is entered.
 *
 * SPACE COMPLEXITY: O(1)
 * - Only one variable used (n).
 */

import java.util.Scanner;

public class FiftyTwo {
    public static void main(String args[]){
    }
}

/**
 * PROBLEM NAME: Enter Multiple of 10
 *
 * PROBLEM STATEMENT:
 * Write a Java program that repeatedly asks the user to enter a number.
 * The loop should continue until the user enters a number that is a
 * multiple of 10. When such a number is entered, the loop should stop.
 *
 * EXAMPLE:
 * Input:
 * 5 → prints 5
 * 23 → prints 23
 * 40 → loop stops (because 40 is a multiple of 10)
 *
 * CONSTRAINTS:
 * - User can enter any integer.
 * - Loop must stop only when n % 10 == 0.
 *
 * APPROACH:
 * - Step 1: Use a do-while loop to continuously take input.
 * - Step 2: Read number from user.
 * - Step 3: Check if the number is divisible by 10.
 * - Step 4: If yes → break the loop.
 * - Step 5: Otherwise print the number and continue.
 *
 * ALGORITHM TYPE:
 * Iteration + Condition-Based Loop Termination
 *
 * TIME COMPLEXITY: O(k)
 * - k = number of user inputs until a multiple of 10 is entered.
 *
 * SPACE COMPLEXITY: O(1)
 * - Only one variable used (n).
 */

// import java.util.Scanner;

// public class FiftyTwo {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         do{
//             System.out.print("ENTER THE NUMBER :");
//             int n = sc.nextInt();
//             if(n % 10 == 0){
//                 break;
//             }
//             System.out.println(n);
//         }while(true);
//     }
// }