// i will generate all case
// horse ros
//     ^   ^  
// f(i,j) i means number of ways to generate w2 from 0 to j by appling operation in w1 0 to i
// here f(4,2) resent number of ways to genrate ros from horse;
// how it works 
// first e and s do not match so i have 3 options
// 1)delete ->> horse ros i-1 , j
//                 ^    ^
// 2)replace ->> horss ros 
//                  ^    ^ 
// i-1 ,j-1 i will replace it obisoly with s so now they matched so i move both i and j
// 3)insert -> horses ros i , j-1
//                 ^   ^ 
// if i inerted s now s an s will match so pointer remins on e so i remains i and j become j-1
// for each delete,replace,inert i will have 1 oprtaion 
// and for each matchd i will have 0 operatin
// finaly i have to find minimum of all;

// base case ->> let say i<0  horse ros 
//                           ^       ^ 
// what f(-1,1) means here? that is no of op to convert empty to ro 
// that will be 2 insertion (j +1);

// now let say j<0  horse  ros
//                     ^  ^
// menas no of op to chnage hors to empty string 
// i wil do 4 delete(i+1);

class Solution {
    int helper(String w1, String w2, int i, int j, int[][] dp) {
        if (i < 0) {
            return j + 1;
        }
        if (j < 0) {
            return i + 1;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        int matched = Integer.MAX_VALUE;
        if (w1.charAt(i) == w2.charAt(j)) {
            matched = helper(w1, w2, i - 1, j - 1, dp);
        }
        int replace = 1 + helper(w1, w2, i - 1, j - 1, dp);
        int insert = 1 + helper(w1, w2, i, j - 1, dp);
        int delete = 1 + helper(w1, w2, i - 1, j, dp);
        return dp[i][j] = Math.min(matched, Math.min(replace, Math.min(insert, delete)));
    }

    public int minDistance(String w1, String w2) {
        int[][] dp = new int[w1.length()][w2.length()];
        for (int[] x : dp) {
            Arrays.fill(x, -1);
        }
        return helper(w1, w2, w1.length() - 1, w2.length() - 1, dp);
    }
}