/** [+5]
 * [Problem Name]
 * Tax Calculation Based on Income Slabs
 *
 * PROBLEM STATEMENT:
 * Given an integer income, calculate tax based on the following rules:
 * - If income < 5,00,000 → tax = 0%
 * - If 5,00,000 ≤ income < 10,00,000 → tax = 20%
 * - If income ≥ 10,00,000 → tax = 30%
 *
 * EXAMPLE:
 * Input:
 *   income = 750000
 *
 * Step-by-step:
 * - income is between 5L and 10L
 * - So tax = 20% of 750000
 * - tax = 150000
 *
 * Output:
 *   YOUR TAX IS : 150000
 *
 * CONSTRAINTS:
 * - Income is an integer
 * - Type casting is required because percentage produces double
 *
 * APPROACH:
 * - Step 1: Read input from user
 * - Step 2: Check first slab (income < 5L)
 * - Step 3: Check second slab (income < 10L)
 * - Step 4: Otherwise apply 30% tax
 *
 * ALGORITHM TYPE:
 * Conditional ladder (if–else-if)
 *
 * TIME COMPLEXITY: O(1)
 *
 * SPACE COMPLEXITY: O(1)
 */

import java.util.Scanner;

public class ThirtyTwo{
    public static void main(String args[]){
        int salary = 750000;
        float tax=0;
        
    }
}

/**
 * [Problem Name]
 * Tax Calculation Based on Income Slabs
 *
 * PROBLEM STATEMENT:
 * Given an integer income, calculate tax based on the following rules:
 * - If income < 5,00,000 → tax = 0%
 * - If 5,00,000 ≤ income < 10,00,000 → tax = 20%
 * - If income ≥ 10,00,000 → tax = 30%
 *
 * EXAMPLE:
 * Input:
 *   income = 750000
 *
 * Step-by-step:
 * - income is between 5L and 10L
 * - So tax = 20% of 750000
 * - tax = 150000
 *
 * Output:
 *   YOUR TAX IS : 150000
 *
 * CONSTRAINTS:
 * - Income is an integer
 * - Type casting is required because percentage produces double
 *
 * APPROACH:
 * - Step 1: Read input from user
 * - Step 2: Check first slab (income < 5L)
 * - Step 3: Check second slab (income < 10L)
 * - Step 4: Otherwise apply 30% tax
 *
 * ALGORITHM TYPE:
 * Conditional ladder (if–else-if)
 *
 * TIME COMPLEXITY: O(1)
 *
 * SPACE COMPLEXITY: O(1)
 */

// import java.util.Scanner;

// public class ThirtyTwo{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int incom = sc.nextInt();
//         int tax;
//         if(incom < 500000){
//             tax = 0;
//         }
//         else if(incom >= 500000 && incom < 1000000){
//             tax = (int)(incom*0.2);
//         }
//         else{
//             tax = (int)(incom*0.3);
//         }
//         System.out.println("YOUR TAX IS :"+tax);
//     }
// }