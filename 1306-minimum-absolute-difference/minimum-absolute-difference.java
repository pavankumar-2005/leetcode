class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(arr);
        int m = Integer.MAX_VALUE;
        for(int i=0; i<arr.length-1; i++){
            m = Math.min(arr[i+1] - arr[i], m);
        }
        List<Integer> lst = new ArrayList<>();
        for(int i=0; i<arr.length-1; i++){
            if(arr[i+1] - arr[i] == m){
                lst.add(arr[i]);
                lst.add(arr[i+1]);
                ans.add(new ArrayList<>(lst));
                lst.clear();
            }
        }
        return ans;
    }
}