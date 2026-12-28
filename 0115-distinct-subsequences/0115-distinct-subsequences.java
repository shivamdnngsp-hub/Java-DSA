// take two pointer one on end of s and one at end of t;
// here it reprsnet how may 0 to j substring of t  is prenset in 0 to i of s
// eg babgbag bag
//          ^   ^  how may time string bag is present in babgbag
// now recurse i can take fist g of babgbag or i can skip it 
// if i pick it remang will be babgba ba
//                                  ^  ^ 
// now find no of times ba comes in babgba;
// if i would have skipped  
// babgba bag
//      ^   ^ 
// now of string bag in babgba
// base cae-> if i reached here  bag first 
//                              ^ 
// means i alredy found out bag so i will return 1
// but if i reached  babgbag
//                  ^
// menas s is finised before finding out t;
class Solution {
    int helper(String s,String t,int i,int j,int[][] dp){
      if(j<0){
        return 1;
      }
      if(i<0){
        return 0;
      }
      if(dp[i][j] != -1){
        return dp[i][j];
      }
      int pick =0;
      int skip = 0;
      if(s.charAt(i) == t.charAt(j)){
        pick = helper(s,t,i-1,j-1,dp);
      }
      skip = helper(s,t,i-1,j,dp);
      return dp[i][j] = pick + skip;
    }

    public int numDistinct(String s, String t) {
        int[][] dp = new int[s.length()][t.length()];
        for(int[] x : dp){
            Arrays.fill(x,-1);
        }
        return helper(s,t,s.length()-1,t.length()-1,dp);
    }
}