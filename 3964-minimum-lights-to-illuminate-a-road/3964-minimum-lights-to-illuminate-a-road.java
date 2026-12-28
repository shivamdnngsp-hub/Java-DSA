class Solution {
    public int minLights(int[] lights) {
        List<List<Integer>> L = new ArrayList<>();
        int n = lights.length;
        
        for (int i = 0; i < lights.length; i++) {
         if (lights[i] != 0) {
        L.add(Arrays.asList(Math.max(0, i - lights[i]),Math.min(n - 1, i + lights[i])));
    }
}
L.sort((a, b) -> Integer.compare(a.get(0), b.get(0)));
   for (int i = 0; i < L.size() - 1; i++) {
    if (L.get(i).get(1) >= L.get(i+1).get(0)) {
        L.get(i).set(1,Math.max(L.get(i).get(1), L.get(i + 1).get(1)) );
        L.remove(i + 1);
        i--;
    }
}


int total = 0;

for(int i = 0;i<L.size()-1;i++){
    int count = L.get(i+1).get(0) - L.get(i).get(1)-1;
    if(count > 0){
       total += (count + 2)/3;
    }

}

if(L.size() == 0){
     total += (lights.length  + 2)/3;
}else{
    
    int lCount = (L.get(0).get(0) +2)/3;
    int rCount = (n-1 -L.get(L.size()-1).get(1)  + 2)/3;
     total += lCount + rCount;
}





return total;
        
    }
}