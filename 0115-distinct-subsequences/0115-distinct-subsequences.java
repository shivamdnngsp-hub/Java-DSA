
class Solution {
    int helper(String s, String t, int i, int j, int[][] dp) {
        if (j < 0) {
            return 1;
        }
        if (i < 0) {
            return 0;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        int pick = 0;
        int skip = 0;
        if (s.charAt(i) == t.charAt(j)) {
            pick = helper(s, t, i - 1, j - 1, dp);
        }
        skip = helper(s, t, i - 1, j, dp);
        return dp[i][j] = pick + skip;
    }

    public int numDistinct(String s, String t) {
        int[][] dp = new int[s.length()+1][t.length()+1];
        for (int i = 0; i <= s.length(); i++) {
            dp[i][0] = 1;
        }

        for (int j = 1; j <= t.length(); j++) {
            dp[0][j] = 0;
        }// why j =1 as if j == 0; dp[anything][0] should be one that has alredy be set by first loop
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 1; j <= t.length(); j++) {
                int pick = 0;
                if (s.charAt(i - 1) == t.charAt(j - 1)) {
                    pick = dp[i - 1][j - 1];
                }
               int  skip = dp[i - 1][j];
                dp[i][j] = pick + skip;
            }
        }

        return dp[s.length()][t.length()];
    }
}