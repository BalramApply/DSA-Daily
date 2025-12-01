/** [+7]
 * [Problem Name]
 * What will be the output?
 *
 * PROBLEM STATEMENT:
 * Three integer variables x, y, and z are initialized to the same value.
 * A series of compound assignment operations are performed, and the final
 * values of x, y, and z must be determined.
 *
 * EXAMPLE:
 * Initial values:
 *   x = 2
 *   y = 2
 *   z = 2
 *
 * Step-by-step:
 * 1) x += y
 *      x = x + y
 *      x = 2 + 2 = 4
 *
 * 2) y -= z
 *      y = y - z
 *      y = 2 - 2 = 0
 *
 * 3) z /= (x + y)
 *      z = z / (x + y)
 *      z = 2 / (4 + 0)
 *      z = 2 / 4
 *      Since int division → z = 0
 *
 * FINAL OUTPUT:
 *   X IS :4
 *   Y IS :0
 *   Z IS :0
 *
 * CONSTRAINTS:
 * - Integer division truncates decimal part
 * - All operations are sequential and depend on updated values
 *
 * APPROACH:
 * - Step 1: Initialize all variables to 2
 * - Step 2: Apply compound assignments one by one
 * - Step 3: Print the final values of x, y, z
 *
 * ALGORITHM TYPE:
 * Basic arithmetic and assignment operations
 *
 * TIME COMPLEXITY: O(1)
 * - Constant operations only
 *
 * SPACE COMPLEXITY: O(1)
 * - Only three integer variables
 */


public class twentyFour {
    public static void main(String args[]){
        int x, y, z;

        x = y = z = 2;
        x += y;
        y -= z;
        z /= (x + y);
        System.out.println(" X IS :" +x+"\n Y IS :"+y+"\n Z IS :"+z); // Ans x : , y : , z : ,
    }
}

/**
 * [Problem Name]
 * What will be the output?
 *
 * PROBLEM STATEMENT:
 * Three integer variables x, y, and z are initialized to the same value.
 * A series of compound assignment operations are performed, and the final
 * values of x, y, and z must be determined.
 *
 * EXAMPLE:
 * Initial values:
 *   x = 2
 *   y = 2
 *   z = 2
 *
 * Step-by-step:
 * 1) x += y
 *      x = x + y
 *      x = 2 + 2 = 4
 *
 * 2) y -= z
 *      y = y - z
 *      y = 2 - 2 = 0
 *
 * 3) z /= (x + y)
 *      z = z / (x + y)
 *      z = 2 / (4 + 0)
 *      z = 2 / 4
 *      Since int division → z = 0
 *
 * FINAL OUTPUT:
 *   X IS :4
 *   Y IS :0
 *   Z IS :0
 *
 * CONSTRAINTS:
 * - Integer division truncates decimal part
 * - All operations are sequential and depend on updated values
 *
 * APPROACH:
 * - Step 1: Initialize all variables to 2
 * - Step 2: Apply compound assignments one by one
 * - Step 3: Print the final values of x, y, z
 *
 * ALGORITHM TYPE:
 * Basic arithmetic and assignment operations
 *
 * TIME COMPLEXITY: O(1)
 * - Constant operations only
 *
 * SPACE COMPLEXITY: O(1)
 * - Only three integer variables
 */


// public class twentyFour {
//     public static void main(String args[]){
//         int x, y, z;

//         x = y = z = 2;
//         x += y;
//         y -= z;
//         z /= (x + y);
//         System.out.println("X IS :" +x+"\n Y IS :"+y+"\n Z IS :"+z); // x = 4, y = 0, z = 0
//     }
// }
