// # Check Good Integer

// **Description:** Calculate the sum of the digits and the sum of their squares, then check whether the difference between them is at least 50.

// **Approach:** Traverse the number digit by digit and calculate both sums using modulo and division.

// **Time Complexity:** O(log₁₀ n) – Each digit is processed once.

// **Space Complexity:** O(1) – Uses only a constant amount of extra space.

// ## Code

class Solution {
    public boolean checkGoodInteger(int n) {
        int sum=0;
        int ssum=0;
        while(n != 0){
            int digit = n % 10;
            sum +=digit;
            ssum+=digit*digit;
            n = n /10;
        }
        if(ssum - sum>=50){
            return true;
        }
        return false;
    }
}
