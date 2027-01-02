class Solution {
    
    List<List<String>> ans = new ArrayList<>();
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

    void helper(int i,String s, boolean[][] isPalindrome,List<String> l){

         if (i == s.length()) {
            ans.add(new ArrayList<>(l));
            return;
        }

       for(int k = i;k<s.length();k++){
         if (isPalindrome[i][k]) {
                l.add(s.substring(i, k + 1));
                helper(k + 1, s,isPalindrome,l);
                l.remove(l.size() - 1);
            }
       }
    }


    public List<List<String>> partition(String s) {
        boolean[][] isPalindrome = new boolean[s.length()][s.length()];
          for(int i = 0;i<s.length();i++){
            for(int j = i;j<s.length();j++){
                isPalindrome[i][j] = isPalin(s,i,j);
            }
        }

        List<String> l = new ArrayList<>();
        helper(0,s,isPalindrome,l);
return ans;
    }
}