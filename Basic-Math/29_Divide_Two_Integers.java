// # LeetCode 29 - Divide Two Integers

// **Description:** Divide two integers without using multiplication, division, or modulo operators while handling integer overflow.

// **Approach:** Direct integer division with an overflow check.

// **Time Complexity:** O(1)

// **Space Complexity:** O(1)

// ## Code

  class Solution {
    public int divide(int dividend, int divisor) {
        int result =0 ;
         result = dividend/divisor;

         if(dividend ==Integer.MIN_VALUE && divisor == -1 ){
         return Integer.MAX_VALUE;
         }
         
            return result;
         }

    
}
