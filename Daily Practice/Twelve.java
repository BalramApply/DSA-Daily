/** [+10]
 * [12. TYPE PROMOTION]
 *
 * PROBLEM STATEMENT:
 * Demonstrate Java's type promotion rules during arithmetic operations.
 * - char → int promotion
 * - byte + short + char → promoted to int before operation
 * - byte arithmetic requires explicit casting after operations
 *
 * EXAMPLE:
 * char a = 'a' (97), char b = 'b' (98)
 * a - b → 97 - 98 = -1 (stored in int)
 *
 * short + byte + char → promoted to int → needs explicit casting to store in byte
 *
 * byte m = 5
 * m * 2 → result is int → must be explicitly cast back to byte
 *
 * CONSTRAINTS:
 * - All arithmetic with byte, short, char results in int by default.
 * - Explicit casting is required to store results back into smaller types.
 * - Overflow may occur when casting large int values into byte.
 *
 * APPROACH:
 * - Step 1: Demonstrate char to int promotion through subtraction.
 * - Step 2: Show that arithmetic involving byte, short, and char auto-promotes to int.
 * - Step 3: Perform multiplication on a byte and cast result back to byte.
 *
 * ALGORITHM TYPE:
 * Type Promotion / Explicit Casting
 *
 * TIME COMPLEXITY: O(1)
 * - Only basic arithmetic operations.
 *
 * SPACE COMPLEXITY: O(1)
 * - Uses a few primitive variables only.
 */

public class Twelve {
    public static void main(String[] args) {
        char a = 'a';
        char b = 'b';
       
        System.out.println("CHAR TO INT IMPLICIT CONVERSION : "+c);

        short s = 5;
        byte t = 15;
        char d = 'c';
       
        
        System.out.println("SHORT, BYTE, CHAR TO BYTE IMPLICIT CONVERSION : "+y);
        byte m = 5;
        
        
        System.out.print("BYTE IMPLICIT CONVERSION : "+n);
    }
}

/**
 * [12. TYPE PROMOTION]
 *
 * PROBLEM STATEMENT:
 * Demonstrate Java's type promotion rules during arithmetic operations.
 * - char → int promotion
 * - byte + short + char → promoted to int before operation
 * - byte arithmetic requires explicit casting after operations
 *
 * EXAMPLE:
 * char a = 'a' (97), char b = 'b' (98)
 * a - b → 97 - 98 = -1 (stored in int)
 *
 * short + byte + char → promoted to int → needs explicit casting to store in byte
 *
 * byte m = 5
 * m * 2 → result is int → must be explicitly cast back to byte
 *
 * CONSTRAINTS:
 * - All arithmetic with byte, short, char results in int by default.
 * - Explicit casting is required to store results back into smaller types.
 * - Overflow may occur when casting large int values into byte.
 *
 * APPROACH:
 * - Step 1: Demonstrate char to int promotion through subtraction.
 * - Step 2: Show that arithmetic involving byte, short, and char auto-promotes to int.
 * - Step 3: Perform multiplication on a byte and cast result back to byte.
 *
 * ALGORITHM TYPE:
 * Type Promotion / Explicit Casting
 *
 * TIME COMPLEXITY: O(1)
 * - Only basic arithmetic operations.
 *
 * SPACE COMPLEXITY: O(1)
 * - Uses a few primitive variables only.
 */

// public class Twelve {
//     public static void main(String[] args) {
//         // Declaring two character variables
//         char a = 'a'; // ASCII value of 'a' is 97
//         char b = 'b'; // ASCII value of 'b' is 98

//         // Subtracting ASCII values of 'a' and 'b'
//         int c = a - b; // 97 - 98 = -1
//         System.out.println("CHAR TO INT IMPLICIT CONVERSION : "+c);

//         // Declaring different primitive data types
//         short x = 5;
//         byte y = 25;
//         char z = 'c'; // ASCII value of 'c' is 99

//         // Performing addition of characters and integer values
//         byte bty = (byte) (a + b + c); // (97 + 98 - 1) = 194, cast to byte (-62 due to overflow)
//         System.out.println("SHORT, BYTE, CHAR TO BYTE IMPLICIT CONVERSION : "+bty);

//         // Multiplication and explicit typecasting
//         byte m = 5;
//         byte n = (byte) (m * 2); // 5 * 2 = 10, explicitly cast to byte
//         System.out.print("BYTE IMPLICIT CONVERSION : "+n); // Output: 10
//     }
// }