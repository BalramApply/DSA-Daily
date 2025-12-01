/** [+6]
 * [Problem Name]
 * What will be the output?
 *
 * PROBLEM STATEMENT:
 * You are given integers x, y, a, b, c.
 * A complex arithmetic expression is evaluated using operator precedence.
 * You must compute the final value of the expression.
 *
 * GIVEN:
 *   x = 9, y = 12
 *   a = 2, b = 4, c = 6
 *
 * EXPRESSION:
 *   exp = 4 / 3 * (x + 34)
 *         + 9 * (a + b * c)
 *         + (3 + y * (2 + a)) / (a + b * y)
 *
 * STEP-BY-STEP:
 *
 * PART 1:
 *   4 / 3 = 1      (integer division)
 *   (x + 34) = (9 + 34) = 43
 *   → 1 * 43 = 43
 *
 * PART 2:
 *   b * c = 4 * 6 = 24
 *   a + (b * c) = 2 + 24 = 26
 *   9 * 26 = 234
 *
 * PART 3:
 *   (2 + a) = (2 + 2) = 4
 *   y * 4 = 12 * 4 = 48
 *   3 + 48 = 51
 *
 *   (a + b * y):
 *      b * y = 4 * 12 = 48
 *      a + 48 = 2 + 48 = 50
 *
 *   51 / 50 = 1   (integer division)
 *
 * FINAL:
 *   exp = 43 + 234 + 1 = 278
 *
 * OUTPUT:
 *   VALUE IS : 278
 *
 * CONSTRAINTS:
 * - Integer arithmetic → division truncates decimals
 * - Operator precedence applies (*, / before +)
 *
 * APPROACH:
 * - Step 1: Evaluate inner brackets first
 * - Step 2: Apply multiplication/division
 * - Step 3: Apply addition
 * - Step 4: Sum all parts
 *
 * ALGORITHM TYPE:
 * Arithmetic evaluation
 *
 * TIME COMPLEXITY: O(1)
 *
 * SPACE COMPLEXITY: O(1)
 */


public class TwentyFive {
    public static void main(String args[]){
        int x = 9, y = 12;
        int a =2, b = 4, c = 6;

        int exp = 4 / 3 * (x + 34) + 9 * (a + b * c) + (3 + y * (2 + a)) / (a + b * y);
        System.out.println("VALUE IS :"+exp);   // Ans = 
    }
}

/**
 * [Problem Name]
 * What will be the output?
 *
 * PROBLEM STATEMENT:
 * You are given integers x, y, a, b, c.
 * A complex arithmetic expression is evaluated using operator precedence.
 * You must compute the final value of the expression.
 *
 * GIVEN:
 *   x = 9, y = 12
 *   a = 2, b = 4, c = 6
 *
 * EXPRESSION:
 *   exp = 4 / 3 * (x + 34)
 *         + 9 * (a + b * c)
 *         + (3 + y * (2 + a)) / (a + b * y)
 *
 * STEP-BY-STEP:
 *
 * PART 1:
 *   4 / 3 = 1      (integer division)
 *   (x + 34) = (9 + 34) = 43
 *   → 1 * 43 = 43
 *
 * PART 2:
 *   b * c = 4 * 6 = 24
 *   a + (b * c) = 2 + 24 = 26
 *   9 * 26 = 234
 *
 * PART 3:
 *   (2 + a) = (2 + 2) = 4
 *   y * 4 = 12 * 4 = 48
 *   3 + 48 = 51
 *
 *   (a + b * y):
 *      b * y = 4 * 12 = 48
 *      a + 48 = 2 + 48 = 50
 *
 *   51 / 50 = 1   (integer division)
 *
 * FINAL:
 *   exp = 43 + 234 + 1 = 278
 *
 * OUTPUT:
 *   VALUE IS : 278
 *
 * CONSTRAINTS:
 * - Integer arithmetic → division truncates decimals
 * - Operator precedence applies (*, / before +)
 *
 * APPROACH:
 * - Step 1: Evaluate inner brackets first
 * - Step 2: Apply multiplication/division
 * - Step 3: Apply addition
 * - Step 4: Sum all parts
 *
 * ALGORITHM TYPE:
 * Arithmetic evaluation
 *
 * TIME COMPLEXITY: O(1)
 *
 * SPACE COMPLEXITY: O(1)
 */


// public class TwentyFive {
//     public static void main(String args[]){
//         int x = 9, y = 12;
//         int a =2, b = 4, c = 6;

//         int exp = 4 / 3 * (x + 34) + 9 * (a + b * c) + (3 + y * (2 + a)) / (a + b * y);
//         System.out.println("VALUE IS :"+exp);    // Ans = 278
//     }
// }
