/** [+7]
 * [Problem Name]
 * What will be the output?
 *
 * PROBLEM STATEMENT:
 * You are given two integer variables x and y.
 * Two expressions are evaluated:
 *   exp1 = (x * y / x)
 *   exp2 = (x * (y / x))
 * You need to determine the final output printed by the program.
 *
 * EXAMPLE:
 * Input: x = 2, y = 5
 * Output:
 *   EXPRESSION FIRST IS :5
 *   EXPRESSION SECOND IS :4
 *
 * Explanation:
 * - Expression 1: (x * y / x)
 *     = (2 * 5 / 2)
 *     = (10 / 2)
 *     = 5
 *
 * - Expression 2: (x * (y / x))
 *     Inside bracket: (y / x) = (5 / 2)
 *     Since both are integers → integer division → result = 2
 *     So exp2 = (2 * 2) = 4
 *
 * CONSTRAINTS:
 * - Uses integer division (truncates decimal part)
 * - No special constraints, simple arithmetic operations
 * - Edge case: When x = 0 → division by zero (not applicable here)
 *
 * APPROACH:
 * - Step 1: Read integer values x and y
 * - Step 2: Evaluate expression exp1 directly using arithmetic with operator precedence
 * - Step 3: Evaluate expression exp2 while handling integer division in parentheses
 * - Step 4: Print results
 *
 * ALGORITHM TYPE:
 * Basic arithmetic evaluation (no loops/conditions)
 *
 * TIME COMPLEXITY: O(1)
 * - Constant time operations only
 *
 * SPACE COMPLEXITY: O(1)
 * - Only simple integer variables are used
 */

public class TwentyTwo {
    public static void main(String args[]){
        int x = 2, y = 5;

        int exp1 = (x * y / x);
        int exp2 = (x * (y / x ));

        System.out.println("EXPRESSION FIRST IS : "+exp1);   // ans = 
        System.out.print("EXPRESSION SECOND IS : "+exp2);    // ans = 
    }
}

/**
 * [Problem Name]
 * What will be the output?
 *
 * PROBLEM STATEMENT:
 * You are given two integer variables x and y.
 * Two expressions are evaluated:
 *   exp1 = (x * y / x)
 *   exp2 = (x * (y / x))
 * You need to determine the final output printed by the program.
 *
 * EXAMPLE:
 * Input: x = 2, y = 5
 * Output:
 *   EXPRESSION FIRST IS :5
 *   EXPRESSION SECOND IS :4
 *
 * Explanation:
 * - Expression 1: (x * y / x)
 *     = (2 * 5 / 2)
 *     = (10 / 2)
 *     = 5
 *
 * - Expression 2: (x * (y / x))
 *     Inside bracket: (y / x) = (5 / 2)
 *     Since both are integers → integer division → result = 2
 *     So exp2 = (2 * 2) = 4
 *
 * CONSTRAINTS:
 * - Uses integer division (truncates decimal part)
 * - No special constraints, simple arithmetic operations
 * - Edge case: When x = 0 → division by zero (not applicable here)
 *
 * APPROACH:
 * - Step 1: Read integer values x and y
 * - Step 2: Evaluate expression exp1 directly using arithmetic with operator precedence
 * - Step 3: Evaluate expression exp2 while handling integer division in parentheses
 * - Step 4: Print results
 *
 * ALGORITHM TYPE:
 * Basic arithmetic evaluation (no loops/conditions)
 *
 * TIME COMPLEXITY: O(1)
 * - Constant time operations only
 *
 * SPACE COMPLEXITY: O(1)
 * - Only simple integer variables are used
 */

// public class twentyTwo {
//     public static void main(String args[]){
//         int x = 2, y = 5;

//         int exp1 = (x * y / x);
//         int exp2 = (x * (y / x ));

//         System.out.println("EXPRESSION FIRST IS :"+exp1);   // ans = 5
//         System.out.print("EXPRESSION SECOND IS :"+exp2);    // ans = 4
//     }
// }