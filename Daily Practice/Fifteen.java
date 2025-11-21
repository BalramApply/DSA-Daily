/** [+3]
 * [15. TOTAL COST OF STATIONERY ITEMS]
 *
 * PROBLEM STATEMENT:
 * Input the cost of 3 items using the float data type:
 * - Pencil
 * - Pen
 * - Eraser
 * You must calculate:
 * 1. The total cost (sum of all items)
 * 2. The final bill after adding 18% tax (GST)
 *
 * EXAMPLE:
 * Input:
 * Pencil = 5.5
 * Pen = 10
 * Eraser = 3
 * Output:
 * BILL : 18.5
 * TOTAL BILL WITH 18% TAX : 21.83
 *
 * CONSTRAINTS:
 * - Prices can be decimal values (float used)
 * - Input must be non-negative values
 *
 * APPROACH:
 * - Step 1: Take float inputs for the cost of a pencil, pen, and eraser.
 * - Step 2: Compute total = pencil + pen + eraser.
 * - Step 3: Calculate tax = 18% of total (0.18 * total).
 * - Step 4: Add tax to total to get final bill.
 *
 * ALGORITHM TYPE:
 * Simple Arithmetic / Billing Calculation
 *
 * TIME COMPLEXITY: O(1)
 * - Only arithmetic operations are used.
 *
 * SPACE COMPLEXITY: O(1)
 * - Uses a few float variables.
 */


import java.util.Scanner;

public class Fifteen {
    public static void main(String args[]){
        

        // Taking price inputs from the user
        System.out.print("ENTER THE PRICE OF A PENCIL : ");
        

        System.out.print("ENTER THE PRICE OF A PEN : ");
       

        System.out.print("ENTER THE PRICE OF AN ERASER: ");
        

        // Calculating total price
        
        System.out.println("BILL : " + total);

        // Calculating bill with 18% tax
        
        
        System.out.println("TOTAL BILL WITH 18% TAX : " + newTotal);
    }
}

/**
 * [15. TOTAL COST OF STATIONERY ITEMS]
 *
 * PROBLEM STATEMENT:
 * Input the cost of 3 items using the float data type:
 * - Pencil
 * - Pen
 * - Eraser
 * You must calculate:
 * 1. The total cost (sum of all items)
 * 2. The final bill after adding 18% tax (GST)
 *
 * EXAMPLE:
 * Input:
 * Pencil = 5.5
 * Pen = 10
 * Eraser = 3
 * Output:
 * BILL : 18.5
 * TOTAL BILL WITH 18% TAX : 21.83
 *
 * CONSTRAINTS:
 * - Prices can be decimal values (float used)
 * - Input must be non-negative values
 *
 * APPROACH:
 * - Step 1: Take float inputs for the cost of a pencil, pen, and eraser.
 * - Step 2: Compute total = pencil + pen + eraser.
 * - Step 3: Calculate tax = 18% of total (0.18 * total).
 * - Step 4: Add tax to total to get final bill.
 *
 * ALGORITHM TYPE:
 * Simple Arithmetic / Billing Calculation
 *
 * TIME COMPLEXITY: O(1)
 * - Only arithmetic operations are used.
 *
 * SPACE COMPLEXITY: O(1)
 * - Uses a few float variables.
 */

// import java.util.Scanner;

// public class Fifteen {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in); // Create Scanner object

//         // Taking price inputs from the user
//         System.out.print("ENTER THE PRICE OF A PENCIL : ");
//         float pencil = sc.nextFloat();

//         System.out.print("ENTER THE PRICE OF A PEN : ");
//         float pen = sc.nextFloat();

//         System.out.print("ENTER THE PRICE OF AN ERASER: ");
//         float eraser = sc.nextFloat();

//         // Calculating total price
//         float total = pencil + pen + eraser;
//         System.out.println("BILL : " + total);

//         // Calculating bill with 18% tax
//         float tax = 0.18f * total;
//         float newTotal = total + tax;
//         System.out.println("TOTAL BILL WITH 18% TAX : " + newTotal);
//     }
// }