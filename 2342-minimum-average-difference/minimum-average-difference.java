class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] pre = new long[n];
        long[] suf = new long[n];
        pre[0] = nums[0];
        suf[n-1] = nums[n-1];
        for(int i=1; i<n; i++){
            pre[i] = nums[i] + pre[i-1];
        }
        for(int i=n-2; i>=0; i--){
            suf[i] = nums[i] + suf[i+1];
        }
        int idx = 0;
        long minAvg = Integer.MAX_VALUE;
        for(int i=0; i<n-1; i++){
            long cur = Math.abs((pre[i] / (i + 1)) - suf[i+1] /(n - i - 1));
            if(cur < minAvg){
                minAvg = cur;
                idx = i;
            }
        }
        if(Math.abs((pre[n-1]/n) - 0) < minAvg){
            minAvg = pre[n-1]/n;
            idx = n-1;
        }
        return idx;
    }
}