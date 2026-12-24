class Solution {
    public int removeDuplicates(int[] nums) {
        int right = 1;
        int left = 0;
        int i = 1;
        
        while(right<nums.length){
            if(nums[right] == nums[left]){
                right++;
            }
            else {
                nums[i++] = nums[right];
                left = right;
                right++;
                
            }
        }
        return i;
        
    }
}