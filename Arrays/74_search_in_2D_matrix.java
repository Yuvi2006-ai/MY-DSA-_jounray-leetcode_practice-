// LeetCode 74 - Search a 2D Matrix

// Description: Check if target exists in an m x n matrix with sorted rows and strictly increasing row boundaries.

// Approach: Binary search over virtual 1D indices [0, m*n - 1], mapping mid to (mid / col, mid % col).

// Time Complexity: O(log(m * n))

// Space Complexity: O(1)

//code

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int col= matrix[0].length;
        int row=  matrix.length;
         
         int low = 0;
         int high = row*col-1;

         while(low<=high){
           int  mid = (low +high)/2;
            int r =mid/col;
            int c = mid%col;

            if(target ==matrix[r][c]){
                      return true;

            }else if(target>matrix[r][c]){
                low = mid+1;
            }else{
                high = mid-1;
            }

         }
         return false;
            
        }
        
    }
