// build dp for longest cmmom subsequnce 
// not rest is alike printing lcs with some modification
// i will addd common character once and rest all;
class Solution {
    public String shortestCommonSupersequence(String str1, String str2) {
        int[][] dp = new int[str1.length() + 1][str2.length() + 1];

        for (int i = 1; i <= str1.length(); i++) {
            for (int j = 1; j <= str2.length(); j++) {
                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);

            }
        }
        int i = str1.length();
        int j  = str2.length();
        StringBuilder sb = new StringBuilder();

        while(i>0 && j>0){
            if(str1.charAt(i-1) == str2.charAt(j-1)){
               sb.append(str1.charAt(i-1));
               i--;
               j--;
            }else if(dp[i-1][j] > dp[i][j-1]){
                sb.append(str1.charAt(i-1));
                i--;
            }else{
                sb.append(str2.charAt(j-1));
                j--;
            }
        }
// now there can be a case when let say i became 0 and j did not or vice versa
// so if i became zero means character of str1 and lcs are alredy added but remaing 
// charcter of str2 are still to be added so i need to add them also;
while(i>0){
    sb.append(str1.charAt(i-1));
    i--;
}

while(j>0){
    sb.append(str2.charAt(j-1));
    j--;
}

return sb.reverse().toString();

    }
}