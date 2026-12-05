//# LeetCode 9 - Palindrome Number

//**Description:** Check whether an integer is a palindrome by reversing its digits and comparing it with the original number.

//**Time Complexity:** O(log n)

//**Space Complexity:** O(1)

//## Code

//```java

class Solution {
    public boolean isPalindrome(int x) {
        int a= x;
        int reversrno = 0;
        if(x<0){
            return false;
        }else{
            while(x !=0){
                int digit = x% 10;
                 reversrno = reversrno*10 + digit;
                x = x/10;
                
            }
        }
            if(reversrno == a){
                return true;
            }
            return false;
        
      
       
 
    }
}
