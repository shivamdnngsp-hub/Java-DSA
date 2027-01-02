class Solution {
    int mpalin(int i,int j,String s){
        int change =0;
        while(i<j){
            if(s.charAt(i) != s.charAt(j)){
                change++;
            }
             i++;
             j--;
        }
        return change;
    }
    
    int helper(int i,String s,int k,int[][] makePalin,int[][] dp){
     
        if(k == 1){
            return makePalin[i][s.length()-1];
        }

if(dp[i][k] !=-1){
    return dp[i][k];
}
        int min = Integer.MAX_VALUE;
        for(int p = i;p<s.length();p++){
            int remainingRight =s.length() -1 -p;
            if(remainingRight>k-2){
               int changes = makePalin[i][p] + helper(p+1,s,k-1,makePalin,dp);
                min = Math.min(changes,min);
            }
        }
        return dp[i][k] = min;
    }



    public int palindromePartition(String s, int k) {
        int[][] makePalin = new int[s.length()][s.length()];
        for(int i = 0;i<s.length();i++){
            for(int j = i;j<s.length();j++){
                makePalin[i][j] = mpalin(i,j,s);
            }
        }
        int[][] dp = new int[s.length()][k+1];
        for(int[] x : dp){
            Arrays.fill(x,-1);
        }
        int ans = helper(0,s,k,makePalin,dp);
        return  ans ;
    }
}