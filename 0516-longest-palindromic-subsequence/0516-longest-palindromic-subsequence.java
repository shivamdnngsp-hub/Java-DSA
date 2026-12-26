// reveser the string fing longest common subsequnce
// instd of actully revsering play with index
class Solution {
    int helper(int i,int j,String s,int[][] dp){
        if(i<0 || j == s.length()){
            return 0;
        }
        if(dp[i][j] != -1){
          return dp[i][j];
        }
        if(s.charAt(i) == s.charAt(j)) return 1 + helper(i-1,j+1,s,dp);
        return dp[i][j] = Math.max(helper(i-1,j,s,dp),helper(i,j+1,s,dp));
    }
    public int longestPalindromeSubseq(String s) {
        int[][] dp = new int[s.length()+1][s.length()+1];
          for(int[] x : dp){
            Arrays.fill(x,-1);
        }
        return helper(s.length()-1,0,s,dp);
    }
}