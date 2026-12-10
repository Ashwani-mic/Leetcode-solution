class Solution {
    public int removeDuplicates(int[] nums) {
        int left = 0;
        int right = 1;
        int[] arr = new int[nums.length];
        int j = 0;
       
        
        while(right <nums.length){
            if(nums[left] ==nums[right]){
                right++;
            }
            else{
                arr[j++] = nums[left];
                left = right;
                right++;
                
               
            }
        }
        arr[j++] = nums[left];
        for(int i = 0;i<j;i++){
            nums[i] = arr[i];
        }
        
        return j;
       
        
    }
}