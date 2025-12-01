/** [+6]
 * [Problem Name]
 * Check age category (adult, teenager, or not adult)
 *
 * PROBLEM STATEMENT:
 * Given an age value, determine the correct category:
 * 1. If age ≥ 18 → Print "adult : drive, vote"
 * 2. If 13 < age < 18 → Print "teenager"
 * 3. Otherwise → Print "not adult"
 *
 * EXAMPLE:
 * Input:
 *   age = 16
 *
 * Step-by-step:
 * - First if: (age >= 18) → 16 >= 18 → false → no output
 *
 * - Second if: (age > 13 && age < 18)
 *       16 > 13 → true
 *       16 < 18 → true
 *       → condition true → prints "teenager"
 *
 * - Because second 'if' is true, the 'else' DOES NOT run.
 *
 * Output:
 *   teenager
 *
 * CONSTRAINTS:
 * - Age is an integer
 * - else belongs only to the second if
 *
 * APPROACH:
 * - Step 1: Check adult condition
 * - Step 2: Check teenager condition
 * - Step 3: If teenager is false → print "not adult"
 *
 * ALGORITHM TYPE:
 * Conditional evaluation (if-else)
 *
 * TIME COMPLEXITY: O(1)
 *
 * SPACE COMPLEXITY: O(1)
 */

public class TwnetyEight {
    public static void main(String args[]){
        int age = 19;
       
    }
}

/**
 * [Problem Name]
 * Check age category (adult, teenager, or not adult)
 *
 * PROBLEM STATEMENT:
 * Given an age value, determine the correct category:
 * 1. If age ≥ 18 → Print "adult : drive, vote"
 * 2. If 13 < age < 18 → Print "teenager"
 * 3. Otherwise → Print "not adult"
 *
 * EXAMPLE:
 * Input:
 *   age = 16
 *
 * Step-by-step:
 * - First if: (age >= 18) → 16 >= 18 → false → no output
 *
 * - Second if: (age > 13 && age < 18)
 *       16 > 13 → true
 *       16 < 18 → true
 *       → condition true → prints "teenager"
 *
 * - Because second 'if' is true, the 'else' DOES NOT run.
 *
 * Output:
 *   teenager
 *
 * CONSTRAINTS:
 * - Age is an integer
 * - else belongs only to the second if
 *
 * APPROACH:
 * - Step 1: Check adult condition
 * - Step 2: Check teenager condition
 * - Step 3: If teenager is false → print "not adult"
 *
 * ALGORITHM TYPE:
 * Conditional evaluation (if-else)
 *
 * TIME COMPLEXITY: O(1)
 *
 * SPACE COMPLEXITY: O(1)
 */


// public class twentySix {
//     public static void main(String args[]){
//         int age = 16;
//         if(age >= 18){
//             System.out.println("ADULT : DRIVE, VOTE");
//         }
//         if(age > 13 && age < 18){
//             System.out.println("TEENAGER");
//         }
//         else{
//              System.out.println("not ADULT");
//         }
//     }
// }
