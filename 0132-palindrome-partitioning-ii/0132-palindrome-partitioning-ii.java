
class Solution {
     boolean isPalin(String s, int i, int j) {
    while (i < j) {
        if (s.charAt(i) != s.charAt(j)) {
            return false;
        }
        i++;
        j--;
    }
    return true;
}


    int helper(int i, int j, String s, int[][] dp, boolean[][] isPalindrome) {
        if (i >= j) {
            return 0;
        }
        if (isPalindrome[i][j] == true) {
           return 0;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        int min = Integer.MAX_VALUE;
        for (int k = i; k < j; k++) {
            int cuts = Integer.MAX_VALUE;
            if(isPalindrome[i][k] == true){
               cuts = 1 + helper(i, k, s, dp, isPalindrome) + helper(k + 1, j, s, dp, isPalindrome);
            }
            min = Math.min(cuts, min);
        }
        return dp[i][j] = min;
    }

    public int minCut(String s) {
        boolean[][] isPalindrome = new boolean[s.length()][s.length()];
        for(int i = 0;i<s.length();i++){
            for(int j = i;j<s.length();j++){
                isPalindrome[i][j] = isPalin(s,i,j);
            }
        }

        int[][] dp = new int[s.length()][s.length()];
        for (int[] x : dp) {
            Arrays.fill(x, -1);
        }
      
        return helper(0, s.length() - 1, s, dp, isPalindrome);
    }
}