class Solution {
    public void solve(int[] nums, int t, int idx, List<Integer> cur, List<List<Integer>> ans){
        if(t == 0){
            ans.add(new ArrayList<>(cur));
            return;
        }
        for(int i=idx; i<nums.length; i++){
            if(nums[i] > t) return;
            cur.add(nums[i]);
            solve(nums, t-nums[i], i, cur, ans);
            cur.remove(cur.size() - 1);
        }
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> cur = new ArrayList<>();
        Arrays.sort(candidates);
        solve(candidates, target, 0, cur, ans);
        return ans;
    }
}