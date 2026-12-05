// # LeetCode 66 - Plus One

// **Description:** Add one to a large integer represented as an array of digits and return the resulting array.

// **Approach:** Traverse the array from right to left, handling carry by resetting 9s to 0. If all digits are 9, create a new array with 1 at the beginning.

// **Time Complexity:** O(n) – In the worst case, we traverse all n digits.

// **Space Complexity:** O(n) – In the worst case, a new array of size n+1 is created.

// ## Code

  class Solution {
    public int[] plusOne(int[] digits) {
        for(int i = digits.length-1;i>=0;i--){
        if(digits[i]!=9){
            digits[i]++;
            return digits;
        }
          digits[i]= 0;
        }
        int result[] = new int[digits.length+1];
        result[0] = 1;
        return result;
    }
}
