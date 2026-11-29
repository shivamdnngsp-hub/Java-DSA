class Solution {
    int helper(int i,int j, String t1,String t2,int[][] dp){
        if(i<0 || j<0){
            return 0;
        }

        if(dp[i][j] != -1){
            return dp[i][j];
        }

        if(t1.charAt(i) == t2.charAt(j)){
            return 1 + helper(i-1,j-1,t1,t2,dp);
        }
        return dp[i][j] =  0 + Math.max(helper(i-1,j,t1,t2,dp),helper(i,j-1,t1,t2,dp));
    }
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] dp = new int[text1.length()][text2.length()];
        for(int[] x : dp){
            Arrays.fill(x,-1);
        }
        return helper(text1.length()-1,text2.length()-1,text1,text2,dp);
    }
}