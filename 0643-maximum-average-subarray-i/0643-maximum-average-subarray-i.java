class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int curr = 0;
        for(int i=0;i<k;i++){
            curr += nums[i];
        }
        double max_avg = curr;

        for(int i=1;i<=n-k;i++){
            curr = curr - nums[i-1] + nums[i+k-1];
            if(curr>max_avg){
                max_avg = curr;
            }
        }
        return max_avg/k;
    }
}