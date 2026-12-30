class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> mp = new HashMap<>();
        for(int i=0; i<arr.length; i++){
            String s = arr[i];
            mp.put(s, mp.getOrDefault(s, 0) + 1);
        }
        for(int i=0; i<arr.length; i++){
            String s = arr[i];
            if(mp.get(s) == 1) k--;
            if(k == 0) return s;
        }
        return "";
    }
}