/** [+4]
 * [Topic Name]
 * LOGICAL OPERATORS
 *
 * PROBLEM STATEMENT:
 * Demonstrate the use of logical operators in Java:
 * - Logical AND (&&)
 * - Logical OR (||)
 * - Logical NOT (!)
 *
 * EXAMPLE:
 * Logical AND:
 * Input: (3 < 2) && (3 < 5)
 * Output: false
 * Explanation: Both conditions must be true, but 3 < 2 is false.
 *
 * Logical OR:
 * Input: (3 < 2) || (3 < 5)
 * Output: true
 * Explanation: At least one condition is true (3 < 5), so the result is true.
 *
 * Logical NOT:
 * Input: !(3 < 5)
 * Output: false
 * Explanation: Negates the result of the condition (3 < 5) which is true.
 *
 * CONSTRAINTS:
 * - Operands must be boolean expressions.
 *
 * APPROACH:
 * - Step 1: Write boolean expressions using relational operators
 * - Step 2: Apply logical operators (&&, ||, !)
 * - Step 3: Print the results using System.out.println
 *
 * ALGORITHM TYPE:
 * Direct logical operations
 *
 * TIME COMPLEXITY: O(1)
 * - Each logical operation takes constant time
 *
 * SPACE COMPLEXITY: O(1)
 * - Only a few primitive variables are used
 */


public class Nineteen {
    public static void main(String args[]){
        int a=5;
        int b=10;
        // Logical AND (&&) - Both conditions must be true
        System.out.println("AND OPERATOR : "); 
        
        // Logical OR (||) - At least one condition must be true
        System.out.println("OR OPERATOR : "); 
        
        // Logical NOT (!) - Negates the condition
        System.out.println("NOT OPERATOR : "); 
    }
}
/**
 * [Topic Name]
 * LOGICAL OPERATORS
 *
 * PROBLEM STATEMENT:
 * Demonstrate the use of logical operators in Java:
 * - Logical AND (&&)
 * - Logical OR (||)
 * - Logical NOT (!)
 *
 * EXAMPLE:
 * Logical AND:
 * Input: (3 < 2) && (3 < 5)
 * Output: false
 * Explanation: Both conditions must be true, but 3 < 2 is false.
 *
 * Logical OR:
 * Input: (3 < 2) || (3 < 5)
 * Output: true
 * Explanation: At least one condition is true (3 < 5), so the result is true.
 *
 * Logical NOT:
 * Input: !(3 < 5)
 * Output: false
 * Explanation: Negates the result of the condition (3 < 5) which is true.
 *
 * CONSTRAINTS:
 * - Operands must be boolean expressions.
 *
 * APPROACH:
 * - Step 1: Write boolean expressions using relational operators
 * - Step 2: Apply logical operators (&&, ||, !)
 * - Step 3: Print the results using System.out.println
 *
 * ALGORITHM TYPE:
 * Direct logical operations
 *
 * TIME COMPLEXITY: O(1)
 * - Each logical operation takes constant time
 *
 * SPACE COMPLEXITY: O(1)
 * - Only a few primitive variables are used
 */


// public class Nineteen {
//     public static void main(String[] args) {
//         // Logical AND (&&) - Both conditions must be true
//         System.out.println("AND OPERATOR " + ((3 < 2) && (3 < 5))); // false
        
//         // Logical OR (||) - At least one condition must be true
//         System.out.println("OR OPERATOR " + ((3 < 2) || (3 < 5))); // true
        
//         // Logical NOT (!) - Negates the condition
//         System.out.println("NOT OPERATOR" + (!(3 < 5))); // false
//     }
// }
