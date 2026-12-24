// # LeetCode 2586 - Count the Number of Vowel Strings in a Range

// **Category:** Array, String

// **Description:** Count the number of strings that start and end with a vowel within the given index range.

// **Approach:** Traverse the words from left to right. Check whether the first and last characters of each word are vowels. If both are vowels, increment the count.

// **Time Complexity:** O(n * m) - Traverses the given range and checks the first and last characters of each word. (m = maximum word length)

// **Space Complexity:** O(1) - Uses only constant extra space.

// ## Code

 import java.util.*;
class Solution {
    public int vowelStrings(String[] words, int left, int right) {
        int n = words.length;
          int count =0;
        for(int i =left;i<=right;i++){
           
                int m =words[i].length();
                if((words[i].charAt(0)=='a'||words[i].charAt(0)=='e'||words[i].charAt(0)=='i'||words[i].charAt(0)=='o'||words[i].charAt(0)=='u')  && ( words[i].charAt(m-1)=='a'||words[i].charAt(m-1)=='e'||words[i].charAt(m-1)=='i'||words[i].charAt(m-1) =='o'||words[i].charAt(m-1)=='u')){
                    count++;
                }
            
        }

        
        
        return count;
    }
}
