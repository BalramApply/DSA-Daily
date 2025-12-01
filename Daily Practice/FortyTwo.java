/** [+2]
 * PROBLEM NAME: Calendar Year – Leap Year Check
 *
 * PROBLEM STATEMENT:
 * Write a Java program that takes a year as input and prints whether it is a leap year or not.
 *
 * EXAMPLE:
 * Input: year = 2000
 * Output: 2000 IS A LEAP YEAR
 * Explanation:
 * - 2000 is divisible by 4
 * - 2000 is divisible by 400
 * Therefore, it is a leap year.
 *
 * CONSTRAINTS:
 * - Year must be a positive integer.
 * - Leap year rules:
 *      1. Year divisible by 4 → possible leap year
 *      2. If divisible by 100 → NOT a leap year unless...
 *      3. Divisible by 400 → definitely a leap year
 * - Edge cases: Centuries like 1700, 1800, 1900 (not leap), but 2000, 2400 (leap)
 *
 * APPROACH:
 * - Step 1: Check if year is divisible by 4 → x
 * - Step 2: Check if year is not divisible by 100 → y
 * - Step 3: Check if year is divisible by both 100 and 400 → z
 * - Step 4: If (x AND (y OR z)) → leap year
 * - Step 5: Otherwise → not a leap year
 *
 * ALGORITHM TYPE:
 * Conditional logic (nested leap-year rule)
 *
 * TIME COMPLEXITY: O(1)
 * - Only arithmetic and boolean checks.
 *
 * SPACE COMPLEXITY: O(1)
 * - Only boolean variables x, y, z are used.
 */

import java.util.Scanner;

public class FortyTwo {
    public static void main(String args[]){
        System.out.println("ENTER THE YEAR : ");
    }
}

/**
 * PROBLEM NAME: Calendar Year – Leap Year Check
 *
 * PROBLEM STATEMENT:
 * Write a Java program that takes a year as input and prints whether it is a leap year or not.
 *
 * EXAMPLE:
 * Input: year = 2000
 * Output: 2000 IS A LEAP YEAR
 * Explanation:
 * - 2000 is divisible by 4
 * - 2000 is divisible by 400
 * Therefore, it is a leap year.
 *
 * CONSTRAINTS:
 * - Year must be a positive integer.
 * - Leap year rules:
 *      1. Year divisible by 4 → possible leap year
 *      2. If divisible by 100 → NOT a leap year unless...
 *      3. Divisible by 400 → definitely a leap year
 * - Edge cases: Centuries like 1700, 1800, 1900 (not leap), but 2000, 2400 (leap)
 *
 * APPROACH:
 * - Step 1: Check if year is divisible by 4 → x
 * - Step 2: Check if year is not divisible by 100 → y
 * - Step 3: Check if year is divisible by both 100 and 400 → z
 * - Step 4: If (x AND (y OR z)) → leap year
 * - Step 5: Otherwise → not a leap year
 *
 * ALGORITHM TYPE:
 * Conditional logic (nested leap-year rule)
 *
 * TIME COMPLEXITY: O(1)
 * - Only arithmetic and boolean checks.
 *
 * SPACE COMPLEXITY: O(1)
 * - Only boolean variables x, y, z are used.
 */

// public class FortyTwo {
//     public static void main(String args[]){
//         int year = 2000;

//         boolean x = (year % 4 ) == 0;
//         System.out.println(x);
//         boolean y = (year % 100 ) != 0;
//         System.out.println(y);
//         boolean z = ((year % 100 == 0 ) && (year % 400 == 0));
//         System.out.println(z);
//         if(x && (y || z)){
//             System.out.println(year+" IS A LEAP YEAR :");
//         }
//         else{
//             System.out.println(year+" IS NOT A LEAP YEAR :");
//         }
//     }
// }
