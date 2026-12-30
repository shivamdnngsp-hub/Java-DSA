class Solution {
    public String kthDistinct(String[] arr, int k) {
          Map<String, Integer> mpp = new HashMap<>();

        for (String s : arr) {
            mpp.put(s, mpp.getOrDefault(s, 0) + 1);
        }

        for (String s : arr) {
            if (mpp.get(s) == 1) {
                k--;
                if (k == 0) return s;
            }
        }

        return "";
    }
}