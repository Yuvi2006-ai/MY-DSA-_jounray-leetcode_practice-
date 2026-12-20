// LeetCode 4144 - Sum of Subarray Extremum Ratios I

// Description: Sum of max(subarray) / min(subarray) over all non-empty contiguous subarrays.

// Approach: Nested loops over subarray bounds with stream min/max accumulation.

// Time Complexity: O(n^3)

// Space Complexity: O(1)

//code

import java.util.Arrays;

    class Solution {
    public double extremumRatioSum(int[] nums) {
        int i=0;
        int j=0;
        double ratio = 0;
         double mx=0;
        double mn =0;
        

        while(i<nums.length ){
            for(j=i;j<nums.length;j++){
                
                 mx = Arrays.stream(nums,i,j+1).max().getAsInt();
                 mn = Arrays.stream(nums,i,j+1).min().getAsInt();
                 
               
                double a = mx/mn;
                ratio+=a;
                
            }
            i++;
        }
        return ratio;
    }
}
