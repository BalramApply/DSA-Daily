/** [+10]
 * [16. RESULT — TYPE OF THE FINAL EXPRESSION]
 *
 * PROBLEM STATEMENT:
 * Determine the final data type of a complex arithmetic expression involving
 * byte, char, short, int, float, and double.  
 * The expression evaluated is:
 * (f * b) + (i % c) - (d * s)
 *
 * EXAMPLE (with given values):
 * b = 4  
 * c = 'a' → ASCII 97  
 * s = 512  
 * i = 1000  
 * f = 3.14  
 * d = 99.9954  
 *
 * Step-by-step:
 * f * b → float * byte → float  
 * i % c → int % char → int % int → int  
 * d * s → double * short → double  
 *
 * FINAL EXPRESSION:
 * float + int - double → promoted to double
 * Therefore, result is of type **double**.
 *
 * CONSTRAINTS:
 * - Uses Java’s automatic type promotion rules.
 * - No overflow issues except normal precision loss in floating operations.
 *
 * APPROACH:
 * - Step 1: Define variables of different primitive types.
 * - Step 2: Apply arithmetic operators.
 * - Step 3: Observe Java’s type promotion (smaller → larger type).
 * - Step 4: Print the final computed double result.
 *
 * ALGORITHM TYPE:
 * Type Promotion / Mixed-Type Arithmetic
 *
 * TIME COMPLEXITY: O(1)
 * - Only a few arithmetic operations.
 *
 * SPACE COMPLEXITY: O(1)
 * - Uses only primitive variables.
 */

public class Sixteen {
    public static void main(String args[]) {
        byte b = 4;
        char c = 'a';   // ASCII value of 'a' is 97
        short s = 512;
        int i = 1000;
        float f = 3.14f;
        double d = 99.9954;

        // Calculation breakdown
        double result = (f * b) + (i % c) - (d * s);
        System.out.println("RESULT OF THE EXPRESSION IS : "+result); // Expected Output : 
    }
}

/**
 * [16. RESULT — TYPE OF THE FINAL EXPRESSION]
 *
 * PROBLEM STATEMENT:
 * Determine the final data type of a complex arithmetic expression involving
 * byte, char, short, int, float, and double.  
 * The expression evaluated is:
 * (f * b) + (i % c) - (d * s)
 *
 * EXAMPLE (with given values):
 * b = 4  
 * c = 'a' → ASCII 97  
 * s = 512  
 * i = 1000  
 * f = 3.14  
 * d = 99.9954  
 *
 * Step-by-step:
 * f * b → float * byte → float  
 * i % c → int % char → int % int → int  
 * d * s → double * short → double  
 *
 * FINAL EXPRESSION:
 * float + int - double → promoted to double
 * Therefore, result is of type **double**.
 *
 * CONSTRAINTS:
 * - Uses Java’s automatic type promotion rules.
 * - No overflow issues except normal precision loss in floating operations.
 *
 * APPROACH:
 * - Step 1: Define variables of different primitive types.
 * - Step 2: Apply arithmetic operators.
 * - Step 3: Observe Java’s type promotion (smaller → larger type).
 * - Step 4: Print the final computed double result.
 *
 * ALGORITHM TYPE:
 * Type Promotion / Mixed-Type Arithmetic
 *
 * TIME COMPLEXITY: O(1)
 * - Only a few arithmetic operations.
 *
 * SPACE COMPLEXITY: O(1)
 * - Uses only primitive variables.
 */

// public class Sixteen {
//     public static void main(String args[]) {
//         byte b = 4;
//         char c = 'a';   // ASCII value of 'a' is 97
//         short s = 512;
//         int i = 1000;
//         float f = 3.14f;
//         double d = 99.9954;

//         // Calculation breakdown
//         double result = (f * b) + (i % c) - (d * s);
//         System.out.println("RESULT OF THE EXPRESSION IS : "+result); // Expected Output ?
//     }
// }
