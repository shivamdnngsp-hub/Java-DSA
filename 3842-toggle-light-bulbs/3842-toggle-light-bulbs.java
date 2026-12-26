class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> ans = new HashSet<>();
        for(int i = 0;i<bulbs.size();i++){
            int bulb = bulbs.get(i);
            if(ans.contains(bulb)){
                ans.remove(bulb);
            }else{
                ans.add(bulb);
            }
        }
    
       List<Integer> ansL = new ArrayList<>(ans);
       Collections.sort(ansL);
       return ansL;
    }
}