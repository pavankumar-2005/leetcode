class Solution {
    public int dominantIndex(int[] nums) {
        int n = nums.length;
        int fmax = 0, smax = 0;
        int ans = -1;
        for(int i=0; i<nums.length; i++){
            if(nums[i] > fmax){
                smax = fmax;
                fmax = nums[i];
                ans = i;
            }
            else if(nums[i] > smax) smax = nums[i];
        }
        return fmax >= smax * 2 ? ans : -1;
    }
}