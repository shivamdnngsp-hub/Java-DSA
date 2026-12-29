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
    boolean helper(int i,int j,String s,String p,Boolean[][] dp){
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
           return false;
        }
        
        if(dp[i][j] != null){
            return dp[i][j];
        }

        if(s.charAt(i) == p.charAt(j) || p.charAt(j) == '?'){
           if(helper(i-1,j-1,s,p,dp)) return dp[i][j] = true;
        }
      
        if(p.charAt(j) == '*'){
            if(helper(i,j-1,s,p,dp)) return dp[i][j] = true;
            if(helper(i-1,j,s,p,dp)) return dp[i][j] = true;
        }
       return dp[i][j] =  false;
    }
    public boolean isMatch(String s, String p) {
        Boolean[][] dp = new Boolean[s.length()][p.length()];
       
        return helper(s.length()-1,p.length()-1,s,p,dp);
    }
}