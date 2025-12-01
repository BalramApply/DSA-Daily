/** [+4]
 * [Problem Name] Pass/Fail Using Ternary Operator
 * 
 * PROBLEM STATEMENT:
 * Given a student's marks, determine whether the student has passed or failed using a ternary operator.
 * A student passes if marks are 33 or above; otherwise, the student fails.
 * 
 * EXAMPLE:
 * Input: 67
 * Output: PASS
 * Explanation:
 * Since 67 >= 33, the student meets the passing criteria.
 * 
 * CONSTRAINTS:
 * - mark is an integer between 0 and 100 (typical range)
 * - Pass mark is fixed at 33
 * - Edge case: exactly 33 should return "PASS"
 * 
 * APPROACH:
 * - Step 1: Take an integer value representing marks.
 * - Step 2: Check if the mark is greater than or equal to 33.
 * - Step 3: If true → return "PASS"; otherwise → "FAIL" using the ternary operator.
 * 
 * ALGORITHM TYPE:
 * Simple conditional check using Ternary Operator
 * 
 * TIME COMPLEXITY: O(1)
 * - Only one comparison is performed.
 * 
 * SPACE COMPLEXITY: O(1)
 * - No additional structures used.
 */


public class ThirtyFive {
    public static void main(String args[]){
        int mark = 71;
        String passFail = 
        System.out.println("STUDENT IS : "+passFail);
    }
}

/**
 * [Problem Name] Pass/Fail Using Ternary Operator
 * 
 * PROBLEM STATEMENT:
 * Given a student's marks, determine whether the student has passed or failed using a ternary operator.
 * A student passes if marks are 33 or above; otherwise, the student fails.
 * 
 * EXAMPLE:
 * Input: 67
 * Output: PASS
 * Explanation:
 * Since 67 >= 33, the student meets the passing criteria.
 * 
 * CONSTRAINTS:
 * - mark is an integer between 0 and 100 (typical range)
 * - Pass mark is fixed at 33
 * - Edge case: exactly 33 should return "PASS"
 * 
 * APPROACH:
 * - Step 1: Take an integer value representing marks.
 * - Step 2: Check if the mark is greater than or equal to 33.
 * - Step 3: If true → return "PASS"; otherwise → "FAIL" using the ternary operator.
 * 
 * ALGORITHM TYPE:
 * Simple conditional check using Ternary Operator
 * 
 * TIME COMPLEXITY: O(1)
 * - Only one comparison is performed.
 * 
 * SPACE COMPLEXITY: O(1)
 * - No additional structures used.
 */

// public class ThirtyFive {
//     public static void main(String args[]){
//         int mark = 67;
//         String status = (mark >= 33)? "PASS" : "FAIL";
//         System.out.println(status);
//     }
// }
