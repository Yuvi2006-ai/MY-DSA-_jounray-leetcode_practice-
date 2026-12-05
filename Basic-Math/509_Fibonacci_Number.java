//# LeetCode 509 - Fibonacci Number

// **Description:** Calculate the nth Fibonacci number using recursion, where each number is the sum of the previous two numbers.

// **Approach:** Use recursion with base cases n = 0 and n = 1, and calculate fib(n) = fib(n-1) + fib(n-2).

// **Time Complexity:** O(2ⁿ) – Each recursive call generates two additional recursive calls in the worst case.

// **Space Complexity:** O(n) – Maximum recursion stack depth is n.

// ## Code

class Solution {
    public int fib(int n) {
        if(n==0)return 0;
        if(n==1) return 1;
        return fib(n-1)+fib(n-2);
    }
}
