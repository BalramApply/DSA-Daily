/** [+2]
 * PROBLEM NAME: Analysis the Output
 *
 * PROBLEM STATEMENT:
 * Determine the values of `x` and `y` after evaluating the given ternary expressions.
 *
 * EXAMPLE:
 * a = 63, b = 36
 * x = (a < b) ? true : false
 * y = (a > b) ? a : b
 *
 * CONSTRAINTS:
 * - Uses ternary operator condition ? value_if_true : value_if_false
 * - Simple comparison operators (<, >)
 *
 * APPROACH:
 * - Step 1: Compare a < b → (63 < 36) → false
 * - Step 2: Therefore x = false
 * - Step 3: Compare a > b → (63 > 36) → true
 * - Step 4: Therefore y = a → 63
 *
 * ALGORITHM TYPE:
 * Conditional (Ternary operator)
 *
 * TIME COMPLEXITY: O(1) — single step evaluations
 * SPACE COMPLEXITY: O(1) — only variables a, b, x, y
 *
 * FINAL ANSWERS:
 * x = false
 * y = 63
 */

public class FortyOne {
    public static void main(String args[]){
        int a = 63, b = 36;
        boolean x = (a < b)? true: false;
                System.out.println(x);  // Ans = 
        int y = (a > b)? a : b;
            System.out.println(y);  // Ans = 
    }
}

/**
 * PROBLEM NAME: Analysis the Output
 *
 * PROBLEM STATEMENT:
 * Determine the values of `x` and `y` after evaluating the given ternary expressions.
 *
 * EXAMPLE:
 * a = 63, b = 36
 * x = (a < b) ? true : false
 * y = (a > b) ? a : b
 *
 * CONSTRAINTS:
 * - Uses ternary operator condition ? value_if_true : value_if_false
 * - Simple comparison operators (<, >)
 *
 * APPROACH:
 * - Step 1: Compare a < b → (63 < 36) → false
 * - Step 2: Therefore x = false
 * - Step 3: Compare a > b → (63 > 36) → true
 * - Step 4: Therefore y = a → 63
 *
 * ALGORITHM TYPE:
 * Conditional (Ternary operator)
 *
 * TIME COMPLEXITY: O(1) — single step evaluations
 * SPACE COMPLEXITY: O(1) — only variables a, b, x, y
 *
 * FINAL ANSWERS:
 * x = false
 * y = 63
 */

// public class FortyOne {
//     public static void main(String args[]){
//         int a = 63, b = 36;
//         boolean x = (a < b)? true: false;
//                 System.out.println(x);   // Ans = false
//         int y = (a > b)? a : b;
//             System.out.println(y);   // Ans = 63
//     }
// }
