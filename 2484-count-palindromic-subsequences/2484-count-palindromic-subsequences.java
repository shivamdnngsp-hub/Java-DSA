// approach i need to find all the  palindromic  seq of length 5;
// so what i will do i will bulid a seq like x y _ y x
// there can be 10 X 10 combinations of x and y;

// ............................................
// for(int x = 0;x<=9;x++){
//             for(int y = 0;y<=9;y++){
// ..............................................
// eg i get 1 0 * 0 1 (* means any element can be here);

// now i will apply recursion  on this patter to find how many times i can form 1 0 * 0 1.

// helper(0,0,s,pat) here i is pointer on string and j is pointer on pattern
//        ^ ^
//        i j 

// there are two options if the string and pattern character matches i can select it or skip it 
// and if not matches  i can only skip;
// also if j == 2 menas i am at * here i can also select or not select;
// .....................................................................
//    int take = 0;
//         if(s.charAt(i) == pat[j] || j == 2){
//            take = helper(i+1,j+1,s,pat);
//         }
//         int skip = helper(i+1,j,s,pat);
// .....................................................................
// base case -> if i  crossed the end of pattern menas j ==5 it means i was able to build
// the pattern so return 1;
// and if before j crossing the end of pattern  i crosses the string length it means I was unable to build pattern so return 0;
// .............................................................................
// if(j == 5) return 1;
//         if(i == s.length()) return 0;
// ..........................................................................


class Solution {
    int mod = 1000000007;
    int helper(int i,int j,String s,char[] pat,int[][] dp){
        if(j == 5) return 1;
        if(i == s.length()) return 0;
        if(dp[i][j] != -1){
            return dp[i][j];
        }
         int take = 0;
        if(s.charAt(i) == pat[j] || j == 2){
           take = helper(i+1,j+1,s,pat,dp);
        }
        int skip = helper(i+1,j,s,pat,dp);
        return dp[i][j] =  (int)(((long)take + skip)%mod);
    }

    public int countPalindromes(String s) {
        int ans = 0;
        for(int x = 0;x<=9;x++){
            for(int y = 0;y<=9;y++){
                char[] pat = {(char)('0' + x),(char)('0'+y),'*',(char)('0' + y ),(char)('0' + x)};
                int[][] dp = new int[s.length()][pat.length];
                for(int[] arr : dp){
                    Arrays.fill(arr,-1);
                }
             ans  = (int)((long)(ans + helper(0,0,s,pat,dp))%mod);
            }
        }
        return ans;
    }
}   