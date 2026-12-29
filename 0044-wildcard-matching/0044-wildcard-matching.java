// let say i have ab a?
//                   ^  ^ 
// f(i,j) here f(1,0) reprent wheter a? matches with ab;
// simply ? can be consider a so i will move ab a?
//                                           ^  ^ 
// so baically if both charcter matcher orr if charcter is ? i can move inside
// so   if(s.charAt(i) == p.charAt(j) || p.charAt(j) == '?'){
//            if(helper(i-1,j-1,s,p,dp)) return dp[i][j] = true;
//         }

// now let say i have * now there are twwo case i can consider * to be empty or i can consider 
// * to be a sequence 
// emptty ->  if(helper(i,j-1,s,p,dp)) return dp[i][j] = true;

// if sequence -> there i no nned to loop from seq length 1 to seq length x
// i can do it in recrsion menas 
// let say i have abcdef ab*
//                     ^   ^ 
// i can coniserd * as empty or f so let say i conisderd it as f 
// then i got adcdef ab*
//                ^    ^
// now i can coder star as empty or e 
// if i condered it as empty it means star overall was f 
// and if i condered it as e it menas star overall was ef
// so this is how star case be handled 
// if(p.charAt(j) == '*'){
//             if(helper(i,j-1,s,p,dp)) return dp[i][j] = true;
//             if(helper(i-1,j,s,p,dp)) return dp[i][j] = true;
//         }

// now lets talk about base case 
// let say i became  0 and j can be or not be zero
// eg abcd ***abcd
//   ^       ^ 
// here i becmae 0 but j is not 
// so i can loop in j till char at j is * i can go back and when j reaches <0 return true;
//   if(i<0){
//             while(j>=0){
//                 if(p.charAt(j) != '*'){
//                     return false;
//                 }
//                 j--;
//             }
//             return true;
//         }
// now if j becamae < 0 i alrdey wrote i < 0 case 
// it means i is not less than zero 
// eg   abcd  cd
//        ^  ^ 
// they cannot be same so return false

class Solution {
    
    public boolean isMatch(String s, String p) {
        boolean[][] dp = new boolean[s.length() + 1][p.length() + 1];
        dp[0][0] = true;
        // for(int i = 1;i<=s.length();i++){
        //     dp[i][0] = false;
        // } java alredy has false;
        for (int j = 1; j <= p.length(); j++) {
            dp[0][j] = true;
            for (int k = 1; k <= j; k++) {
                if (p.charAt(k - 1) != '*') {
                    dp[0][j] = false;
                    break;
                }
            }
        }

        for (int i = 1; i <=s.length(); i++) {
            for (int j = 1; j <= p.length(); j++) {
                if (s.charAt(i - 1) == p.charAt(j - 1) || p.charAt(j - 1) == '?') {
                    dp[i][j] = dp[i - 1][j - 1];
                }

                if (p.charAt(j - 1) == '*') {
                    dp[i][j] = dp[i][j - 1] || dp[i - 1][j];
                }
            }
        }

        return dp[s.length()][p.length()];
    }
}