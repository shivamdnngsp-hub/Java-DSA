// find the longest palindromic substrung now the remaing character should be copied to make 
// to make whole string palindromic eg abfcba longest lapndromic is ab now to make rest palindroic i need one more d and c
class Solution {
    int helper(int i ,int j,String s,int[][] dp){
        if(i<0 || j==s.length()){
            return 0;
        }
        if(dp[i][j] != -1) return dp[i][j];
        if(s.charAt(i)== s.charAt(j)) return 1 + helper(i-1,j+1,s,dp);
        return dp[i][j] = Math.max(helper(i,j+1,s,dp),helper(i-1,j,s,dp));
    } 
    public int minInsertions(String s) {
        int[][] dp = new int[s.length()+1][s.length()+1];
        for(int[] x:dp){
            Arrays.fill(x,-1);
        }
        return s.length() - helper(s.length()-1,0,s,dp);
    }
}