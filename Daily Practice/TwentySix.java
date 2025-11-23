/** [+2]
 * [Problem Name]
 * What will be the output?
 *
 * PROBLEM STATEMENT:
 * Given integers x and y, evaluate two expressions using integer arithmetic
 * and operator precedence.
 *
 * GIVEN:
 *   x = 10, y = 5
 *
 * EXPRESSION 1:
 *   exp1 = y * (x / y + x / y)
 *
 * STEP-BY-STEP:
 *   x / y = 10 / 5 = 2
 *   So (x / y + x / y) = 2 + 2 = 4
 *   exp1 = y * 4 = 5 * 4 = 20
 *
 * EXPRESSION 2:
 *   exp2 = y * x / y + y * x + y
 *
 * Operator precedence: * and / first, then +
 *
 *   y * x = 5 * 10 = 50
 *   50 / y = 50 / 5 = 10   (first term)
 *
 *   y * x = 5 * 10 = 50    (second term)
 *
 *   Third term = y = 5
 *
 *   exp2 = 10 + 50 + 5 = 65
 *
 * FINAL OUTPUT:
 *   exp1 = 20
 *   exp2 = 65
 *
 * CONSTRAINTS:
 * - Integer division truncates decimal part
 * - Standard operator precedence applies
 *
 * APPROACH:
 * - Step 1: Evaluate division inside expression 1
 * - Step 2: Evaluate multiplications/divisions in expression 2
 * - Step 3: Add all parts
 *
 * ALGORITHM TYPE:
 * Arithmetic evaluation
 *
 * TIME COMPLEXITY: O(1)
 * SPACE COMPLEXITY: O(1)
 */


public class TwentySix {
    public static void main(String args[]){
        int x = 10, y = 5;
        
        int exp1 = (y * (x / y + x / y));
        int exp2 = (y * x / y + y * x + y);

        System.out.println("VALUE IS :"+exp1);  // Ans : 
        System.out.print("VALUE IS :"+exp2);    // Ans : 
    }
}

/**
 * [Problem Name]
 * What will be the output?
 *
 * PROBLEM STATEMENT:
 * Given integers x and y, evaluate two expressions using integer arithmetic
 * and operator precedence.
 *
 * GIVEN:
 *   x = 10, y = 5
 *
 * EXPRESSION 1:
 *   exp1 = y * (x / y + x / y)
 *
 * STEP-BY-STEP:
 *   x / y = 10 / 5 = 2
 *   So (x / y + x / y) = 2 + 2 = 4
 *   exp1 = y * 4 = 5 * 4 = 20
 *
 * EXPRESSION 2:
 *   exp2 = y * x / y + y * x + y
 *
 * Operator precedence: * and / first, then +
 *
 *   y * x = 5 * 10 = 50
 *   50 / y = 50 / 5 = 10   (first term)
 *
 *   y * x = 5 * 10 = 50    (second term)
 *
 *   Third term = y = 5
 *
 *   exp2 = 10 + 50 + 5 = 65
 *
 * FINAL OUTPUT:
 *   exp1 = 20
 *   exp2 = 65
 *
 * CONSTRAINTS:
 * - Integer division truncates decimal part
 * - Standard operator precedence applies
 *
 * APPROACH:
 * - Step 1: Evaluate division inside expression 1
 * - Step 2: Evaluate multiplications/divisions in expression 2
 * - Step 3: Add all parts
 *
 * ALGORITHM TYPE:
 * Arithmetic evaluation
 *
 * TIME COMPLEXITY: O(1)
 * SPACE COMPLEXITY: O(1)
 */

// public class TwentySix {
//     public static void main(String args[]){
//         int x = 10, y = 5;
        
//         int exp1 = (y * (x / y + x / y));
//         int exp2 = (y * x / y + y * x + y);

//         System.out.println("VALUE IS :"+exp1);   // Ans = 20
//         System.out.print("VALUE IS :"+exp2); // Ans = 65
//     }
// }
