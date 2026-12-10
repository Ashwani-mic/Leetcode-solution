class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        int max = nums[n-1];
        for(int i = 0;i<nums.length;i++){
            if(nums[i] !=i){
                return i;
            }

        }
        return max+1;
        
    }
}