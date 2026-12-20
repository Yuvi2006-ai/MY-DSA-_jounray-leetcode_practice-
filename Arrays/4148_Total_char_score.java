// # LeetCode 4148 - Total Character Score

// **Description:** Calculate the total score of a word based on the limited number of occurrences of each character.

// **Approach:** Traverse each character in `chars` and count its occurrences in `word`. Increment the score only while the occurrence count is less than the corresponding limit.

// **Time Complexity:** O(n * m) - Uses nested loops to traverse both strings.

// **Space Complexity:** O(1) - Uses only a constant amount of extra space.

// ## Code

class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int count =0;
        int ans =0;
        for(int i =0;i<chars.length();i++){
            count = 0;
            for(int j=0;j<word.length();j++){
                if(chars.charAt(i)==word.charAt(j)){
                    
                    if(count<limits[i]){
                        count++;
                        ans++;
                        
                    }
                }
            }
        }
        return ans;
    }
}
