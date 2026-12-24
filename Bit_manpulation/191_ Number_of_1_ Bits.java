// # LeetCode 191 - Number of 1 Bits

// **Category:** Bit Manipulation

// **Description:** Count the number of set bits (1s) in the binary representation of an integer.

// **Approach:** Check the last bit using `n & 1`. If it is 1, increment the count. Right shift `n` by 1 to check the next bit.

// **Time Complexity:** O(32) = O(1) - Checks each bit of a 32-bit integer.

// **Space Complexity:** O(1) - Uses only constant extra space.

// ## Code

class Solution {
    public int hammingWeight(int n) {
        int count = 0;
        while(n>0){
            if((n & 1) != 0){
                count++;
            }
            n = n>>1;
        }
        return count;
    }
}
