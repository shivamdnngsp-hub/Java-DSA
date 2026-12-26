// find length of longest common subsequnce and subtract length of both  string from longest comon subsequence length;
class Solution {
    public int minDistance(String word1, String word2) {
        int[][] dp = new int[word1.length() +1][word2.length()+1];
        for(int i = 1;i<=word1.length();i++){
            for(int j = 1;j<=word2.length();j++){
                if(word1.charAt(i-1) == word2.charAt(j-1))  {
                 dp[i][j] = 1+dp[i-1][j-1];    
            }else{
                dp[i][j] = Math.max(dp[i][j-1],dp[i-1][j]);
            }
        }
        }
        
        int n = dp[word1.length()][word2.length()];
        return word1.length() - n + word2.length() -n;
    }
}