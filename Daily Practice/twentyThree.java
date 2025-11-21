/** [+1]
 * [Problem Name]
 * What will be the output?
 *
 * PROBLEM STATEMENT:
 * Given three integers x, y, and z, the program checks three separate
 * if-conditions and prints output depending on which conditions are true.
 *
 * EXAMPLE:
 * Input:
 *   x = 200, y = 500, z = 200
 *
 * Output:
 *   JAVA
 *
 * Explanation:
 * 1) Condition: (x > y && y > z)
 *      → (200 > 500 && 500 > 200)
 *      → false && true
 *      → false
 *      So "HELLO" is NOT printed.
 *
 * 2) Condition: (z < y && z <= x)
 *      → (200 < 500 && 200 <= 200)
 *      → true && true
 *      → true
 *      So "JAVA" IS printed.
 *
 * 3) Condition: ((y + 200) < x && (y + 150) < z)
 *      → (500 + 200 < 200) && (500 + 150 < 200)
 *      → (700 < 200) && (650 < 200)
 *      → false && false
 *      → false
 *      So "HELLO JAVA" is NOT printed.
 *
 * CONSTRAINTS:
 * - Basic integer comparisons
 * - Independent if-statements (not if-else)
 *
 * APPROACH:
 * - Step 1: Initialize x, y, z
 * - Step 2: Evaluate each condition separately
 * - Step 3: Print output depending on which conditions are true
 *
 * ALGORITHM TYPE:
 * Conditional evaluation
 *
 * TIME COMPLEXITY: O(1)
 * - Only constant-time comparisons
 *
 * SPACE COMPLEXITY: O(1)
 * - Only three integer variables
 */

public class twentyThree {
    public static void main(String arga[]){
        int x = 200, y = 500, z = 200;

        if(x > y && y > z){
            System.out.println("HELLO");    // ans = 
        }

         if(z < y && z <= x){
            System.out.println("JAVA"); // ans = 
        }

         if((y + 200) < x && (y + 150) < z){
            System.out.println("HELLO JAVA");   // ans = 
        }
    }
}

/**
 * [Problem Name]
 * What will be the output?
 *
 * PROBLEM STATEMENT:
 * Given three integers x, y, and z, the program checks three separate
 * if-conditions and prints output depending on which conditions are true.
 *
 * EXAMPLE:
 * Input:
 *   x = 200, y = 500, z = 200
 *
 * Output:
 *   JAVA
 *
 * Explanation:
 * 1) Condition: (x > y && y > z)
 *      → (200 > 500 && 500 > 200)
 *      → false && true
 *      → false
 *      So "HELLO" is NOT printed.
 *
 * 2) Condition: (z < y && z <= x)
 *      → (200 < 500 && 200 <= 200)
 *      → true && true
 *      → true
 *      So "JAVA" IS printed.
 *
 * 3) Condition: ((y + 200) < x && (y + 150) < z)
 *      → (500 + 200 < 200) && (500 + 150 < 200)
 *      → (700 < 200) && (650 < 200)
 *      → false && false
 *      → false
 *      So "HELLO JAVA" is NOT printed.
 *
 * CONSTRAINTS:
 * - Basic integer comparisons
 * - Independent if-statements (not if-else)
 *
 * APPROACH:
 * - Step 1: Initialize x, y, z
 * - Step 2: Evaluate each condition separately
 * - Step 3: Print output depending on which conditions are true
 *
 * ALGORITHM TYPE:
 * Conditional evaluation
 *
 * TIME COMPLEXITY: O(1)
 * - Only constant-time comparisons
 *
 * SPACE COMPLEXITY: O(1)
 * - Only three integer variables
 */


// public class expResult {
//     public static void main(String arga[]){
//         int x = 200, y = 50, z = 200;

//         if(x > y && y > z){
//             System.out.println("HELLO");    // ans = ?
//         }

//          if(z < y && z <= x){
//             System.out.println("JAVA"); // ans = JAVA
//         }

//          if((y + 200) < x && (y + 150) < z){
//             System.out.println("HELLO JAVA");   // ans = ?
//         }
//     }
// }
