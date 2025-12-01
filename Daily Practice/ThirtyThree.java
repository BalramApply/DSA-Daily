/** [+4]
 * [Problem Name]
 * Largest of Three Numbers
 *
 * PROBLEM STATEMENT:
 * Given three numbers a, b, and c, determine which one is the largest and print it.
 *
 * EXAMPLE:
 * Input:
 *   a = 1
 *   b = 3
 *   c = 6
 *
 * STEP-BY-STEP:
 * - First condition: (a >= b && a >= c)
 *     1 >= 3 → false
 *     So this is false → skip
 *
 * - Second condition: (b >= c)
 *     3 >= 6 → false
 *     skip
 *
 * - Else block executes:
 *     print "largest is c"
 *
 * OUTPUT:
 *   largest is c
 *
 * CONSTRAINTS:
 * - Works for all integer values
 * - Comparison done using >= to handle equality cases
 *
 * APPROACH:
 * - Step 1: Compare a with b and c
 * - Step 2: If false, compare b with c
 * - Step 3: Else c is the largest
 *
 * ALGORITHM TYPE:
 * Conditional branching (if–else-if)
 *
 * TIME COMPLEXITY: O(1)
 *
 * SPACE COMPLEXITY: O(1)
 */


public class ThirtyThree {
    public static void main(String args[]){
        int a = 10;
        int b = 8;
        int c = 61;
    
    }
}

/**
 * [Problem Name]
 * Largest of Three Numbers
 *
 * PROBLEM STATEMENT:
 * Given three numbers a, b, and c, determine which one is the largest and print it.
 *
 * EXAMPLE:
 * Input:
 *   a = 1
 *   b = 3
 *   c = 6
 *
 * STEP-BY-STEP:
 * - First condition: (a >= b && a >= c)
 *     1 >= 3 → false
 *     So this is false → skip
 *
 * - Second condition: (b >= c)
 *     3 >= 6 → false
 *     skip
 *
 * - Else block executes:
 *     print "largest is c"
 *
 * OUTPUT:
 *   largest is c
 *
 * CONSTRAINTS:
 * - Works for all integer values
 * - Comparison done using >= to handle equality cases
 *
 * APPROACH:
 * - Step 1: Compare a with b and c
 * - Step 2: If false, compare b with c
 * - Step 3: Else c is the largest
 *
 * ALGORITHM TYPE:
 * Conditional branching (if–else-if)
 *
 * TIME COMPLEXITY: O(1)
 *
 * SPACE COMPLEXITY: O(1)
 */

// public class ThirtyThree {
//     public static void main(String args[]){
//         int a = 1;
//         int b = 3;
//         int c = 6;
//         if(a >= b && (a >= c)){
//             System.out.println("largest is a");
//         }
//         else if(b >= c){
//             System.out.println("largest is b");
//         }
//         else{
//             System.out.println("largest is c");
//         } 
//     }
// }
