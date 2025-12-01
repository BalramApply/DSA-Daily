/** [+10]
 * [Problem Name]
 * Input Handling in Java (Scanner Class)
 *
 * PROBLEM STATEMENT:
 * Demonstrate how to take different types of inputs using the Scanner class
 * in Java: int, float, double, String (word), String (sentence), long, byte,
 * short, and boolean.
 *
 * EXAMPLE:
 * Input:
 * 5
 * 3.14
 * 22.56
 * Hello
 * This is Java input
 * 123456789
 * 12
 * 320
 * true
 *
 * Output:
 * int : 5
 * float : 3.14
 * double : 22.56
 * string (single word) : Hello
 * string (full sentence) : This is Java input
 * long : 123456789
 * byte : 12
 * short : 320
 * boolean : true
 *
 * CONSTRAINTS:
 * - User must enter valid input types.
 * - Scanner reads tokens differently: next() vs nextLine().
 *
 * APPROACH:
 * - Step 1: Create a Scanner object.
 * - Step 2: Read multiple input types using methods:
 *           nextInt(), nextFloat(), nextDouble(), next(), nextLine(),
 *           nextLong(), nextByte(), nextShort(), nextBoolean().
 * - Step 3: Print all collected inputs.
 * - Step 4: Close the Scanner.
 *
 * ALGORITHM TYPE:
 * Basic I/O demonstration.
 *
 * TIME COMPLEXITY: O(1)
 * - Number of operations is fixed.
 *
 * SPACE COMPLEXITY: O(1)
 * - Uses a constant number of variables.
 */

import java.util.Scanner;

public class SIX {
    public static void main(String[] args) {
        
        
        System.out.println("ENTER THE INTEGER : ");


        
        System.out.println("ENTER THE FLOAT : ");
        
        
        System.out.println("ENTER THE DOUBLE : ");
        
       
        System.out.println("ENTER THE LONG : ");
        
       
        System.out.println("ENTER THE SINGLE STRING : ");
        
        
        System.out.println("ENTER THE STRING : ");
        
        
        System.out.println("ENTER THE BYTE : ");
        
     
        System.out.println("ENTER THE SHORT : ");
        
     
        System.out.println("ENTER THE BOOLEAN : ");

    }
}

/**
 * [Problem Name]
 * Input Handling in Java (Scanner Class)
 *
 * PROBLEM STATEMENT:
 * Demonstrate how to take different types of inputs using the Scanner class
 * in Java: int, float, double, String (word), String (sentence), long, byte,
 * short, and boolean.
 *
 * EXAMPLE:
 * Input:
 * 5
 * 3.14
 * 22.56
 * Hello
 * This is Java input
 * 123456789
 * 12
 * 320
 * true
 *
 * Output:
 * int : 5
 * float : 3.14
 * double : 22.56
 * string (single word) : Hello
 * string (full sentence) : This is Java input
 * long : 123456789
 * byte : 12
 * short : 320
 * boolean : true
 *
 * CONSTRAINTS:
 * - User must enter valid input types.
 * - Scanner reads tokens differently: next() vs nextLine().
 *
 * APPROACH:
 * - Step 1: Create a Scanner object.
 * - Step 2: Read multiple input types using methods:
 *           nextInt(), nextFloat(), nextDouble(), next(), nextLine(),
 *           nextLong(), nextByte(), nextShort(), nextBoolean().
 * - Step 3: Print all collected inputs.
 * - Step 4: Close the Scanner.
 *
 * ALGORITHM TYPE:
 * Basic I/O demonstration.
 *
 * TIME COMPLEXITY: O(1)
 * - Number of operations is fixed.
 *
 * SPACE COMPLEXITY: O(1)
 * - Uses a constant number of variables.
 */

// import java.util.Scanner;

// public class SIX {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
        
//         System.out.println("ENTER THE INTEGER : ");
//         int a = sc.nextInt();
        
//         System.out.println("ENTER THE FLOAT : ");
//         float b = sc.nextFloat();
        
//         System.out.println("ENTER THE DOUBLE : ");
//         double c = sc.nextDouble();
        
//         System.out.println("ENTER THE SINGLE STRING : ");
//         String d = sc.next();  // Reads only a single word
        
//         sc.nextLine(); // Consume the leftover newline
        
//         System.out.println("ENTER THE STRING : ");
//         String e = sc.nextLine();  // Reads a full sentence
        
//         System.out.println("ENTER THE LONG : ");
//         long f = sc.nextLong();
        
//         System.out.println("ENTER THE BYTE : ");
//         byte g = sc.nextByte();
        
//         System.out.println("ENTER THE SHORT : ");
//         short h = sc.nextShort();
        
//         System.out.println("ENTER THE BOOLEAN : ");
//         boolean bol = sc.nextBoolean();
        
//     }
// }
