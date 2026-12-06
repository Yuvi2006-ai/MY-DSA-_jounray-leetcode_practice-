// # LeetCode 4134 - K-Step Array Simulation

// **Description:** Simulate an array for exactly k steps by incrementing or decrementing elements according to their neighboring values.

// **Approach:** Create a copy of the current array for each step, calculate all updates using the original array values, and use the updated array for the next step.

// **Time Complexity:** O(n × k) – Each of the k steps processes all n array elements.

// **Space Complexity:** O(n) – An additional array of size n is used to store simultaneous updates.

// ## Code

class Solution {
    public int[] simulateArray(int[] nums, int k) {
        

        
        for(int i= 0;i<k;i++){
            int[] updated = nums.clone();
            for(int j =0;j<nums.length;j++){
                if(j>0 && nums[j]>nums[j-1]){
                    updated[j]++;
                   
                } if(j<(nums.length)-1 && nums[j]<=nums[j+1]){
                   updated[j]--;
                    
                }
            }
             nums = updated;
            
        }
        return nums;
    }
}
