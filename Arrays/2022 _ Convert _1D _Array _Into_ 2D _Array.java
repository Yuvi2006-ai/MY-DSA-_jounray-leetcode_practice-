// # LeetCode 2022 - Convert 1D Array Into 2D Array

// **Category:** Array, Matrix (2D Array)

// **Description:** Convert a 1D array into a 2D array with m rows and n columns.

// **Approach:** Check whether m * n equals the original array length. If equal, use nested loops to fill the 2D array row by row using an index variable. Otherwise, return an empty 2D array.

// **Time Complexity:** O(m * n) - Traverses all elements of the 2D array once.

// **Space Complexity:** O(m * n) - Creates a new 2D array of size m * n.

// ## Code

class Solution {
    public int[][] construct2DArray(int[] original, int m, int n) {
        int arr[][] = new int[m][n];
        int index =0;
       if(m*n ==original.length ){
        for(int i =0;i<m;i++){
             for(int j=0;j<n;j++){
            arr[i][j] = original[index];
                index++;
             }
        }
       }else{
        return new int[0][0];
       }
        return arr;
    }
}
