class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq = new int[101];
        for(int i=0; i<bulbs.size(); i++){
            int ele = bulbs.get(i);
            freq[ele]++;
        }
        List<Integer> lst = new ArrayList<>();
        for(int i=0; i<freq.length; i++){
            if(freq[i] % 2 != 0){
                lst.add(i);
            }
        }
        return lst;
    }
}