# LeetCode 1 - Two Sum

**Description:** Find two distinct indices in an array whose corresponding elements add up to the given target.

**Approach:** Use two nested loops to check every possible pair of elements and return their indices when their sum equals the target.

**Time Complexity:** O(n²) – Two nested loops traverse the array.

**Space Complexity:** O(1) – Uses a fixed-size result array and constant extra variables.

## Code

  class Solution {
    public int[] twoSum(int[] nums, int target) {
        int a[] = new int[2];
        for(int i=0;i<nums.length;i++){
            for(int j = 1 ; j<nums.length;j++){
                if(nums[i]+nums[j] == target&& i < j){
                    a[0] = i;
                    a[1] = j;
                }
            }
        }
        return a;
    }
}
