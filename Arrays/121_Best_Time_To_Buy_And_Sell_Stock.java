// # LeetCode 121 - Best Time to Buy and Sell Stock

// **Description:** Find the maximum profit by buying a stock on one day and selling it on a different future day.

// **Approach:** Track the minimum buying price (`bp`) so far and update the maximum profit whenever a higher selling price is found.

// **Time Complexity:** O(n) - Traverse the prices array once.

// **Space Complexity:** O(1) - Uses only a constant amount of extra space.

// ## Code

class Solution {
    public int maxProfit(int[] prices) {
        int bp = prices[0];
        int profit = 0;

        for( int i =0;i<prices.length;i++){
            if(prices[i]>bp){
                profit = Math.max(prices[i]-bp,profit);
            }else{
                bp = prices[i];
            }
        }
        return profit;
    }
}
