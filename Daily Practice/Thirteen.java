/** [+10]
 * [13. AVERAGE OF THREE NUMBERS]
 *
 * PROBLEM STATEMENT:
 * Take three integers A, B, and C as input from the user and print their average.
 * The average is calculated using the formula: (A + B + C) / 3.
 *
 * EXAMPLE:
 * Input: 10, 20, 30
 * Output: 20
 * Explanation:
 * (10 + 20 + 30) / 3 = 60 / 3 = 20
 *
 * CONSTRAINTS:
 * - Inputs must be integers.
 * - Integer division is used, so decimal values will be truncated.
 * - Works for negative numbers as well.
 *
 * APPROACH:
 * - Step 1: Take three integer inputs A, B, and C using Scanner.
 * - Step 2: Compute the sum (A + B + C).
 * - Step 3: Divide the result by 3 to get the average.
 * - Step 4: Print the final average.
 *
 * ALGORITHM TYPE:
 * Basic Arithmetic / Input-Output
 *
 * TIME COMPLEXITY: O(1)
 * - Only one addition and one division operation.
 *
 * SPACE COMPLEXITY: O(1)
 * - Uses only a few integer variables and a Scanner.
 */


import java.util.Scanner;

public class Thirteen {
    public static void main(String[] args) {
        

        // Taking three integer inputs from the user
        System.out.print("ENTER FIRST NUMBER : ");
        
        
        System.out.print("ENTER SECOND NUMBER : ");
        
        
        System.out.print("ENTER THIRD NUMBER : ");
        

        // Calculating the average
        

        // Displaying the average
        System.out.println("AVERAGE OF "+a+" + "+b+" + "+c+" : " + avg);
    }
}

/**
 * [13. AVERAGE OF THREE NUMBERS]
 *
 * PROBLEM STATEMENT:
 * Take three integers A, B, and C as input from the user and print their average.
 * The average is calculated using the formula: (A + B + C) / 3.
 *
 * EXAMPLE:
 * Input: 10, 20, 30
 * Output: 20
 * Explanation:
 * (10 + 20 + 30) / 3 = 60 / 3 = 20
 *
 * CONSTRAINTS:
 * - Inputs must be integers.
 * - Integer division is used, so decimal values will be truncated.
 * - Works for negative numbers as well.
 *
 * APPROACH:
 * - Step 1: Take three integer inputs A, B, and C using Scanner.
 * - Step 2: Compute the sum (A + B + C).
 * - Step 3: Divide the result by 3 to get the average.
 * - Step 4: Print the final average.
 *
 * ALGORITHM TYPE:
 * Basic Arithmetic / Input-Output
 *
 * TIME COMPLEXITY: O(1)
 * - Only one addition and one division operation.
 *
 * SPACE COMPLEXITY: O(1)
 * - Uses only a few integer variables and a Scanner.
 */


// import java.util.Scanner;

// public class Thirteen {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in); // Create Scanner object for input

//         // Taking three integer inputs from the user
//         System.out.print("ENTER FIRST NUMBER : ");
//         int a = sc.nextInt();
        
//         System.out.print("ENTER SECOND NUMBER : ");
//         int b = sc.nextInt();
        
//         System.out.print("ENTER THIRD NUMBER : ");
//         int c = sc.nextInt();

//         // Calculating the average
//         int avg = (a + b + c) / 3;

//         // Displaying the average
//         System.out.println("AVERAGE OF "+a+" + "+b+" + "+c+" : " + avg);
//     }
// }
