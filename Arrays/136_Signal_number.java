// # LeetCode 136 - Single Number

// **Description:** Find the element that appears only once in an array where every other element appears twice.

// **Approach:** Use the XOR operation on all array elements. Since `a ^ a = 0` and `a ^ 0 = a`, duplicate elements cancel each other, leaving the single number.

// **Time Complexity:** O(n) - Traverse the array once.

// **Space Complexity:** O(1) - Uses only a constant amount of extra space.

// ## Code

class Solution {
    public int singleNumber(int[] nums) {
        int xor =nums[0];
        for(int i =1;i<nums.length;i++){
            xor =xor^nums[i];
        }
        return xor;
    }
}
