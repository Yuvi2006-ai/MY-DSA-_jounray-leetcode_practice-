// # LeetCode 169 - Majority Element

// **Description:** Find the element that appears more than `n/2` times in an array. The majority element is guaranteed to exist.

// **Approach:** Use two nested loops to count the frequency of each element and return the element whose count is greater than `n/2`.

// **Time Complexity:** O(n²) - Two nested loops traverse the array.

// **Space Complexity:** O(1) - Uses only a constant amount of extra space.

// ## Code

class Solution {
    public int majorityElement(int[] nums) {
        int  n = nums.length/2;
        int count = 0;

        for(int i =0;i<nums.length;i++){
            count = 0;
            for(int j =0;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    count++;
                }
            }
            if(count>n){
                return nums[i];
            }
        }
        return 0;
    }
}
