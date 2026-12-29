class Solution {
    boolean helper(int i,String s,Set<String> set,Boolean[] dp){

        if(i == s.length()) return true;
        if(dp[i] != null){
            return dp[i];
        }
     
     StringBuilder sb = new StringBuilder();
     for(int j = i;j<s.length();j++){
        sb.append(s.charAt(j));
        if(set.contains(sb.toString())){
            if(helper(j+1,s,set,dp)) return dp[j] = true;
        }
     }
     return dp[i] = false;
    }
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> set = new HashSet<>(wordDict);
        Boolean[] dp = new Boolean[s.length()];
        return helper(0,s,set,dp);
    }
}