/** [+3]
 * [Problem Name] Calculator Using Switch Statement
 *
 * PROBLEM STATEMENT:
 * Create a simple calculator that performs addition, subtraction, multiplication,
 * or division based on user input. The user enters an operator (+, -, *, /)
 * and two numbers. The program prints the result.
 *
 * EXAMPLE:
 * Input:
 * operator = +
 * a = 10
 * b = 5
 *
 * Output:
 * Addition: 15
 *
 * CONSTRAINTS:
 * - Operator must be one of: +, -, *, /
 * - Division by zero must be handled
 * - Only integer arithmetic is used
 *
 * APPROACH:
 * - Step 1: Take operator and numbers as input from user.
 * - Step 2: Use switch-case to perform the correct operation.
 * - Step 3: Handle division by zero.
 * - Step 4: Print result or error for invalid operator.
 *
 * ALGORITHM TYPE:
 * Switch-Case Based Operation Selection
 *
 * TIME COMPLEXITY: O(1)
 * - Only a single operation is performed.
 *
 * SPACE COMPLEXITY: O(1)
 * - Uses only a few integer variables.
 */

import java.util.Scanner;

public class ThirtySeven {
    public static void main(String[] args) {
        
        System.out.print("ENTER OPERATOR (+, -, *, /): ");
        

        System.out.print("ENTER FIRST NUMBER : ");
      

        System.out.print("ENTER SECOND NUMBER : ");
       

        
    }
}

/**
 * [Problem Name] Calculator Using Switch Statement
 *
 * PROBLEM STATEMENT:
 * Create a simple calculator that performs addition, subtraction, multiplication,
 * or division based on user input. The user enters an operator (+, -, *, /)
 * and two numbers. The program prints the result.
 *
 * EXAMPLE:
 * Input:
 * operator = +
 * a = 10
 * b = 5
 *
 * Output:
 * Addition: 15
 *
 * CONSTRAINTS:
 * - Operator must be one of: +, -, *, /
 * - Division by zero must be handled
 * - Only integer arithmetic is used
 *
 * APPROACH:
 * - Step 1: Take operator and numbers as input from user.
 * - Step 2: Use switch-case to perform the correct operation.
 * - Step 3: Handle division by zero.
 * - Step 4: Print result or error for invalid operator.
 *
 * ALGORITHM TYPE:
 * Switch-Case Based Operation Selection
 *
 * TIME COMPLEXITY: O(1)
 * - Only a single operation is performed.
 *
 * SPACE COMPLEXITY: O(1)
 * - Uses only a few integer variables.
 */

// import java.util.Scanner;

// public class ThirtySeven {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
        
//         // Prompt user for operator input
//         System.out.print("ENTER OPERATOR (+, -, *, /): ");
//         char operator = sc.next().charAt(0);

//         // Prompt user for numbers
//         System.out.print("ENTER FIRST NUMBER : ");
//         int a = sc.nextInt();
//         System.out.print("ENTER SECOND NUMBER : ");
//         int b = sc.nextInt();

//         // Perform operation using switch-case
//         switch (operator) {
//             case '+':
//                 System.out.println("Addition: " + (a + b));
//                 break;
//             case '-':
//                 System.out.println("Subtraction: " + (a - b));
//                 break;
//             case '*':
//                 System.out.println("Multiplication: " + (a * b));
//                 break;
//             case '/':
//                 // Handle division by zero
//                 if (b == 0) {
//                     System.out.println("ERROR: DIVISION BY ZERO IS NOT ALLOWED.");
//                 } else {
//                     System.out.println("DIVISION: " + (a / b));
//                 }
//                 break;
//             default:
//                 System.out.println("ERROR: INVALID OPERATOR! PLEASE ENTER ONE OF +, -, *, /.");
//         }
//     } 
// }