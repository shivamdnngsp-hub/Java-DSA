// tabulation 
// whats base case its i == -1 || j == -1 return 0;
// now in tabultaion i cannot declare base case as dp[-1][j] || dp[i][-1] as 
// so i will shit ome inex formward;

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
        int[][] dp = new int[text1.length()+1][text2.length()+1];
         for(int i = 0;i<text2.length();i++){
            dp[0][i] = 0;// iska mtlb start sae leke -1(eak index shift iya hai) of first string and start sae leke i satk of 
            // other string nothing is common
         }
         for(int i = 0;i<text1.length();i++){
            dp[i][0] = 0;
         }

         for(int i = 1;i<=text1.length();i++){
            for(int j = 1;j<=text2.length();j++){
                if(text1.charAt(i-1) == text2.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                }else dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);

            }
         }

        return dp[text1.length()][text2.length()];
    }
}