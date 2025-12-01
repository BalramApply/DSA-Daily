/** [+10]
 * [14. AREA OF A SQUARE]
 *
 * PROBLEM STATEMENT:
 * Take an integer input representing the side of a square.
 * You must calculate and print the area using the formula: side × side.
 *
 * EXAMPLE:
 * Input: 4
 * Output: 16
 * Explanation:
 * Area = 4 * 4 = 16
 *
 * CONSTRAINTS:
 * - Input must be a valid integer.
 * - Works for positive, zero, and negative values
 *   (negative input results in a positive area because (-n * -n) = n²).
 *
 * APPROACH:
 * - Step 1: Read the side of the square using Scanner.
 * - Step 2: Compute area = side * side.
 * - Step 3: Print the calculated area.
 *
 * ALGORITHM TYPE:
 * Simple Arithmetic / Input-Output
 *
 * TIME COMPLEXITY: O(1)
 * - Only one multiplication is performed.
 *
 * SPACE COMPLEXITY: O(1)
 * - Uses only one integer variable for storing area.
 */


import java.util.Scanner;

public class Fourteen {
    public static void main(String[] args) {  
        
        System.out.print("ENTER THE SIDE OF THE SQUARE : ");
        
        
        System.out.println("AREA OF SQUARE : " + area);
    }
}

/**
 * [14. AREA OF A SQUARE]
 *
 * PROBLEM STATEMENT:
 * Take an integer input representing the side of a square.
 * You must calculate and print the area using the formula: side × side.
 *
 * EXAMPLE:
 * Input: 4
 * Output: 16
 * Explanation:
 * Area = 4 * 4 = 16
 *
 * CONSTRAINTS:
 * - Input must be a valid integer.
 * - Works for positive, zero, and negative values
 *   (negative input results in a positive area because (-n * -n) = n²).
 *
 * APPROACH:
 * - Step 1: Read the side of the square using Scanner.
 * - Step 2: Compute area = side * side.
 * - Step 3: Print the calculated area.
 *
 * ALGORITHM TYPE:
 * Simple Arithmetic / Input-Output
 *
 * TIME COMPLEXITY: O(1)
 * - Only one multiplication is performed.
 *
 * SPACE COMPLEXITY: O(1)
 * - Uses only one integer variable for storing area.
 */


// import java.util.Scanner;

// public class Fourteen {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in); // Create Scanner object

//         // Prompting the user for input
//         System.out.print("ENTER THE SIDE OF THE SQUARE : ");
        
//         // Taking integer input for the side of the square
//         int side = sc.nextInt();

//         // Calculating the area of the square
//         int area = side * side;

//         // Displaying the area
//         System.out.println("AREA OF SQUARE : " + area);
//     }
// }
