class Solution {
    public void solve(int[] nums, int idx, List<Integer> cur, List<List<Integer>> ans){
        ans.add(new ArrayList<>(cur));
        for(int i=idx; i<nums.length; i++){
            if(i > idx && nums[i] == nums[i-1])continue;
            cur.add(nums[i]);
            solve(nums, i+1, cur, ans);
            cur.remove(cur.size()-1);
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<Integer> cur = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        solve(nums, 0, cur, ans);
        return ans;
    }
}