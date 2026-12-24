class Solution {
    public int maxSubArray(int[] nums) {
        int totalsum = nums[0];
        int currentsum = nums[0];
        for(int i=1;i<nums.length;i++){
            currentsum  = Math.max(nums[i] , currentsum+nums[i]);
            totalsum = Math.max(currentsum,totalsum);

        }
        return totalsum;
        
    }
}