class Solution {
    public int secondHighest(String s) {
    int largest = Integer.MIN_VALUE;
    int second = Integer.MIN_VALUE;
    for(char c : s.toCharArray()){
        if (c >= '0' && c <= '9') {
           int val = c - '0';
           if(val>largest){
            second = largest;
            largest = val;
           }
           if(val<largest && val > second){
            second = val;
           }
        }
    }
    return second == Integer.MIN_VALUE ? -1 : second;
    }
}