class Solution {
    public int sumOfSquares(int[] nums) {
        int n = nums.length;
        int sos = 0;
        for(int i=1; i<n; i++){
            if(n % i == 0){
                sos += (nums[i-1] * nums[i-1]);
                System.out.println(sos);
            }
        }
        sos += nums[n-1] * nums[n-1];
        return sos;
    }
}