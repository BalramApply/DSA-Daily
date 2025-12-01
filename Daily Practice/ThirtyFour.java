/** [+4]
 * [Problem Name]
 * 
 * PROBLEM STATEMENT:
 * Given an integer n, determine whether it is odd or even using the ternary operator.
 * 
 * EXAMPLE:
 * Input: 55
 * Output: odd
 * Explanation:
 * 55 % 2 = 1, which is not equal to 0, so the number is odd.
 * 
 * CONSTRAINTS:
 * - n can be any integer (positive, negative, or zero)
 * - Must use the ternary operator for checking odd/even
 * - Edge case: 0 should return "even"
 * 
 * APPROACH:
 * - Step 1: Take an integer input n.
 * - Step 2: Compute n % 2 to determine remainder.
 * - Step 3: Use ternary shorthand:
 *           If remainder == 0 → "even"
 *           Else → "odd"
 * 
 * ALGORITHM TYPE:
 * Simple Conditional Logic using Ternary Operator
 * 
 * TIME COMPLEXITY: O(1)
 * - Only one modulo operation and one conditional check.
 * 
 * SPACE COMPLEXITY: O(1)
 * - No extra data structures used.
 */

public class ThirtyFour {
    public static void main(String args[]){
        int n = 550;

        String oddEven = 
        System.out.println("NUMBER IS : "+oddEven);
    }
}

/**
 * [Problem Name]
 * 
 * PROBLEM STATEMENT:
 * Given an integer n, determine whether it is odd or even using the ternary operator.
 * 
 * EXAMPLE:
 * Input: 55
 * Output: odd
 * Explanation:
 * 55 % 2 = 1, which is not equal to 0, so the number is odd.
 * 
 * CONSTRAINTS:
 * - n can be any integer (positive, negative, or zero)
 * - Must use the ternary operator for checking odd/even
 * - Edge case: 0 should return "even"
 * 
 * APPROACH:
 * - Step 1: Take an integer input n.
 * - Step 2: Compute n % 2 to determine remainder.
 * - Step 3: Use ternary shorthand:
 *           If remainder == 0 → "even"
 *           Else → "odd"
 * 
 * ALGORITHM TYPE:
 * Simple Conditional Logic using Ternary Operator
 * 
 * TIME COMPLEXITY: O(1)
 * - Only one modulo operation and one conditional check.
 * 
 * SPACE COMPLEXITY: O(1)
 * - No extra data structures used.
 */

// public class ThirtyFour {
//     public static void main(String args[]){
//         int n = 55;
//         String type = ((n % 2) == 0) ? "EVEN" : "ODD";
//         System.out.println("NUMBER IS : "+type);
//     }
// }
