// approach-> pre compute all substring wheater they are palidorme or not 
// now pass whole string in recursion 
// choose  postion(k) where to mke partition but here is a catch i wil only select that k 
// such that left substrung is palindrome as i need minimum cuts;
// so since i know left is palindorme i only need to check minimum cut in right substring;
// can also  be done by 1d dp 
// when i do partitiong the right hand substing wil always have last index as s.length()-1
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


    int helper(int i,String s, int[] dp, boolean[][] isPalindrome) {
      
        if (isPalindrome[i][s.length()-1] == true) {
           return 0;
        }

        if (dp[i] != -1) {
            return dp[i];
        }
        int min = Integer.MAX_VALUE;
        for (int k = i; k < s.length(); k++) {
            int cuts = Integer.MAX_VALUE;
            if(isPalindrome[i][k] == true){
               cuts = 1 +  helper(k + 1, s, dp, isPalindrome);
            }
            min = Math.min(cuts, min);
        }
        return dp[i] = min;
    }

    public int minCut(String s) {
        boolean[][] isPalindrome = new boolean[s.length()][s.length()];
        for(int i = 0;i<s.length();i++){
            for(int j = i;j<s.length();j++){
                isPalindrome[i][j] = isPalin(s,i,j);
            }
        }

        int[] dp = new int[s.length()];
            Arrays.fill(dp, -1);
        return helper(0,s, dp, isPalindrome);
    }
}