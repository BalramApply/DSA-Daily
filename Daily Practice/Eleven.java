/** [+10]
 * [TYPE CASTING: FLOAT → INT AND CHAR → INT]
 *
 * PROBLEM STATEMENT:
 * Demonstrate explicit type casting in Java:
 * 1. Converting a float value to an integer.
 * 2. Converting a character to its corresponding ASCII integer value.
 *
 * EXAMPLE:
 * Float Input: 99.99 → Output: 99
 * Char Input: 'a' → Output: 97
 * Explanation:
 * - float → int removes decimal part.
 * - char → int returns ASCII value.
 *
 * CONSTRAINTS:
 * - Explicit casting required because both conversions may lose data.
 * - float → int truncates decimals.
 * - char → int converts to Unicode/ASCII value.
 *
 * APPROACH:
 * - Step 1: Declare a float and explicitly typecast it to int.
 * - Step 2: Declare a char and typecast it to int to get ASCII code.
 * - Step 3: Print both converted results.
 *
 * ALGORITHM TYPE:
 * Type Casting / Explicit Conversion
 *
 * TIME COMPLEXITY: O(1)
 * - Simple assignments and printing operations.
 *
 * SPACE COMPLEXITY: O(1)
 * - Only basic variables are used.
 */

public class Eleven {
    public static void main(String[] args) {
        float a=99.99f;
       
        System.out.println("FLOAT "+a+" TO INT "+i);

        char c='j';
        
        System.out.println("CHAR "+c+" TO INT "+j);
    }
}

/**
 * [TYPE CASTING: FLOAT → INT AND CHAR → INT]
 *
 * PROBLEM STATEMENT:
 * Demonstrate explicit type casting in Java:
 * 1. Converting a float value to an integer.
 * 2. Converting a character to its corresponding ASCII integer value.
 *
 * EXAMPLE:
 * Float Input: 99.99 → Output: 99
 * Char Input: 'a' → Output: 97
 * Explanation:
 * - float → int removes decimal part.
 * - char → int returns ASCII value.
 *
 * CONSTRAINTS:
 * - Explicit casting required because both conversions may lose data.
 * - float → int truncates decimals.
 * - char → int converts to Unicode/ASCII value.
 *
 * APPROACH:
 * - Step 1: Declare a float and explicitly typecast it to int.
 * - Step 2: Declare a char and typecast it to int to get ASCII code.
 * - Step 3: Print both converted results.
 *
 * ALGORITHM TYPE:
 * Type Casting / Explicit Conversion
 *
 * TIME COMPLEXITY: O(1)
 * - Simple assignments and printing operations.
 *
 * SPACE COMPLEXITY: O(1)
 * - Only basic variables are used.
 */

// public class Eleven {
//     public static void main(String[] args) {
//         // Declaring a floating-point variable
//         float marks = 99.99f;
        
//         // Typecasting float to int (removes decimal part)
//         int mark = (int) marks;
        
//         // Printing the integer value
//         System.err.println("FLOAT "+a+" TO INT "+mark);


//         // Declaring a character variable
//         char ch = 'a';
        
//         // Typecasting char to int (ASCII value of 'a')
//         int num = (int) ch;

//         // Printing the ASCII value of character 'a'
//         System.out.println("CHAR "+ch+" TO INT "+num);
//     }
// }
