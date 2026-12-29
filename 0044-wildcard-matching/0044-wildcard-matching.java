class Solution {
    boolean helper(int i,int j,boolean star,String s,String p,Boolean[][] dp){
        if(i<0){
            while(j>=0){
                if(p.charAt(j) != '*'){
                    return false;
                }
                j--;
            }
            return true;
        }
        if(j<0){
            if(star == true){
                return true;
            }
            return false;
        }
        
        if(dp[i][j] != null){
            return dp[i][j];
        }

         if(star == true && s.charAt(i) != p.charAt(j)){
            if(helper(i-1,j,true,s,p,dp)) return dp[i][j] = true;
         }

        if(s.charAt(i) == p.charAt(j)){
           if(helper(i-1,j-1,false,s,p,dp)) return dp[i][j] = true;
        }
        if(p.charAt(j) == '?'){
            if(helper(i-1,j-1,false,s,p,dp)) return dp[i][j] = true;
        }
        if(p.charAt(j) == '*'){
            if(helper(i,j-1,true,s,p,dp)) return dp[i][j] = true;
            if(helper(i-1,j,true,s,p,dp)) return dp[i][j] = true;
        }
       return dp[i][j] =  false;
    }
    public boolean isMatch(String s, String p) {
        Boolean[][] dp = new Boolean[s.length()][p.length()];
       
        return helper(s.length()-1,p.length()-1,false,s,p,dp);
    }
}