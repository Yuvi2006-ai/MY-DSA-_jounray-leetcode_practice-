// # LeetCode 50 - Pow(x, n)

// **Description:** Calculate x raised to the power n (xⁿ), handling positive and negative exponents.

// **Approach:** Use Java's built-in Math.pow() function.

// **Time Complexity:** O(log n) – Java's Math.pow() uses an efficient power calculation algorithm in typical implementations.

// **Space Complexity:** O(1) – Uses constant extra space.

// ## Code

  class Solution {
    public double myPow(double x, int n) {
        return Math.pow(x,n);
    }
}
