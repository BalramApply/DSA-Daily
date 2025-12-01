/** [+4]
 * [Problem Name] Smallest Integer Divisible by K (LeetCode 1015)
 * 
 * PROBLEM STATEMENT:
 * You need to find the smallest positive integer consisting only of digit '1'
 * (like 1, 11, 111, 1111, …) that is divisible by a given integer K.
 * 
 * If no such number exists, return -1.
 * 
 * EXAMPLE:
 * Input: K = 3
 * Numbers formed → 1, 11, 111
 * 111 % 3 = 0  
 * Output: 3  
 * Explanation: The smallest integer made only of 1’s divisible by 3 has length 3.
 * 
 * CONSTRAINTS:
 * - 1 ≤ K ≤ 100,000
 * - If K is divisible by 2 or 5, answer is always -1 (because numbers made of only 1’s end with 1)
 * - Maximum loop required is K times due to remainder repetition principle.
 * 
 * APPROACH:
 * - Step 1: If K % 2 == 0 or K % 5 == 0 → return -1.
 * - Step 2: Build number using remainder logic:
 *           remainder = (remainder * 10 + 1) % K
 *           (This avoids overflow, while simulating numbers like 1, 11, 111)
 * - Step 3: If remainder becomes 0 at any point → return current length.
 * 
 * ALGORITHM TYPE:
 * Modular Arithmetic / Number Theory (Optimized)
 * 
 * TIME COMPLEXITY: O(K)
 * - At most K iterations due to pigeonhole principle.
 * 
 * SPACE COMPLEXITY: O(1)
 * - Only a few integer variables used.
 */

public class OneThusandFifteen {

    // LeetCode solution method
    public static int smallestRepunitDivByK(int k) {
        
    }

    // Main method for testing in VS Code
    public static void main(String[] args) {
        int K = 3; // you can change this for testing
        int result = smallestRepunitDivByK(K);

        System.out.println("K = " + K);
        System.out.println("SMALLEST INTEGER DIVISIBLE BY K : " + result);
    }
}
/**
 * [Problem Name] Smallest Integer Divisible by K (LeetCode 1015)
 * 
 * PROBLEM STATEMENT:
 * You need to find the smallest positive integer consisting only of digit '1'
 * (like 1, 11, 111, 1111, …) that is divisible by a given integer K.
 * 
 * If no such number exists, return -1.
 * 
 * EXAMPLE:
 * Input: K = 3
 * Numbers formed → 1, 11, 111
 * 111 % 3 = 0  
 * Output: 3  
 * Explanation: The smallest integer made only of 1’s divisible by 3 has length 3.
 * 
 * CONSTRAINTS:
 * - 1 ≤ K ≤ 100,000
 * - If K is divisible by 2 or 5, answer is always -1 (because numbers made of only 1’s end with 1)
 * - Maximum loop required is K times due to remainder repetition principle.
 * 
 * APPROACH:
 * - Step 1: If K % 2 == 0 or K % 5 == 0 → return -1.
 * - Step 2: Build number using remainder logic:
 *           remainder = (remainder * 10 + 1) % K
 *           (This avoids overflow, while simulating numbers like 1, 11, 111)
 * - Step 3: If remainder becomes 0 at any point → return current length.
 * 
 * ALGORITHM TYPE:
 * Modular Arithmetic / Number Theory (Optimized)
 * 
 * TIME COMPLEXITY: O(K)
 * - At most K iterations due to pigeonhole principle.
 * 
 * SPACE COMPLEXITY: O(1)
 * - Only a few integer variables used.
 */

// public class OneThusandFifteen {

//     // LeetCode solution method
//     public static int smallestRepunitDivByK(int K) {
//         // If divisible by 2 or 5, impossible
//         if (K % 2 == 0 || K % 5 == 0) {
//             return -1;
//         }

//         int remainder = 0;

//         // Loop at most K times due to remainder cycle guarantee
//         for (int length = 1; length <= K; length++) {
//             remainder = (remainder * 10 + 1) % K;
//             if (remainder == 0) {
//                 return length;
//             }
//         }

//         return -1;
//     }

//     // Main method for testing in VS Code
//     public static void main(String[] args) {
//         int K = 3; // you can change this for testing
//         int result = smallestRepunitDivByK(K);

//         System.out.println("K = " + K);
//         System.out.println("SMALLEST INTEGER DIVISIBLE BY K : " + result);
//     }
// }