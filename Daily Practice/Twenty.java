/** [+2]
 * [Topic Name]
 * RELATIONAL OPERATORS
 *
 * PROBLEM STATEMENT:
 * Demonstrate the use of relational operators in Java:
 * - Equal to (==)
 * - Not equal to (!=)
 * - Greater than (>)
 * - Less than (<)
 * - Greater than or equal to (>=)
 * - Less than or equal to (<=)
 *
 * EXAMPLE:
 * Input: A = 10, B = 5
 * Output:
 * EQUAL TO false
 * NOT EQUAL TO true
 * GREATER THAN true
 * LESS THAN false
 * GREATER THAN OR EQUAL TO true
 * LESS THAN OR EQUAL TO false
 * Explanation:
 * - 10 == 5 → false
 * - 10 != 5 → true
 * - 10 > 5 → true
 * - 10 < 5 → false
 * - 10 >= 5 → true
 * - 10 <= 5 → false
 *
 * CONSTRAINTS:
 * - Both A and B are integers
 *
 * APPROACH:
 * - Step 1: Declare two integer variables A and B
 * - Step 2: Apply each relational operator between A and B
 * - Step 3: Print the result using System.out.println
 *
 * ALGORITHM TYPE:
 * Direct comparison operations
 *
 * TIME COMPLEXITY: O(1)
 * - Each comparison operation takes constant time
 *
 * SPACE COMPLEXITY: O(1)
 * - Only two integer variables are used
 */

public class Twenty {
    public static void main(String args[]){
        // declare two number
        int a=10,b=5;
        // Comparison operators
        System.out.println("EQUAL TO : ");  
        System.out.println("NOT EQUAL TO : ");  
        System.out.println("GREATER THAN : ");  
        System.out.println("LESS THAN : ");  
        System.out.println("GREATER THAN OR EQUAL TO : ");  
        System.out.println("LESS THAN OR EQUAL TO : ");  
    }
}

/**
 * [Topic Name]
 * RELATIONAL OPERATORS
 *
 * PROBLEM STATEMENT:
 * Demonstrate the use of relational operators in Java:
 * - Equal to (==)
 * - Not equal to (!=)
 * - Greater than (>)
 * - Less than (<)
 * - Greater than or equal to (>=)
 * - Less than or equal to (<=)
 *
 * EXAMPLE:
 * Input: A = 10, B = 5
 * Output:
 * EQUAL TO false
 * NOT EQUAL TO true
 * GREATER THAN true
 * LESS THAN false
 * GREATER THAN OR EQUAL TO true
 * LESS THAN OR EQUAL TO false
 * Explanation:
 * - 10 == 5 → false
 * - 10 != 5 → true
 * - 10 > 5 → true
 * - 10 < 5 → false
 * - 10 >= 5 → true
 * - 10 <= 5 → false
 *
 * CONSTRAINTS:
 * - Both A and B are integers
 *
 * APPROACH:
 * - Step 1: Declare two integer variables A and B
 * - Step 2: Apply each relational operator between A and B
 * - Step 3: Print the result using System.out.println
 *
 * ALGORITHM TYPE:
 * Direct comparison operations
 *
 * TIME COMPLEXITY: O(1)
 * - Each comparison operation takes constant time
 *
 * SPACE COMPLEXITY: O(1)
 * - Only two integer variables are used
 */


// public class Twenty {
//     public static void main(String[] args) {
//         int A = 10;
//         int B = 5;

//         // Comparison operators
//         System.out.println("EQUAL TO " + (A == B));  // false
//         System.out.println("NOT EQUAL TO " + (A != B));  // true
//         System.out.println("GREATER THAN " + (A > B));  // true
//         System.out.println("LESS THAN " + (A < B));  // false
//         System.out.println("GREATER THAN OR EQUAL TO " + (A >= B));  // true
//         System.out.println("LESS THAN OR EQUAL TO " + (A <= B));  // false
//     }
// }