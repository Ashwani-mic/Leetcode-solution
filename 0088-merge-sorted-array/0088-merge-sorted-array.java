class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] ans = new int[m+n];
        int k = 0  ; int p = 0;
        for(int i = 0;i<m+n;i++){
            if(k>=m){
                ans[i] = nums2[p++];
            }
            else if (p>=n){
                ans[i] = nums1[k++];
            }
           else if(nums1[k] <nums2[p]){
            ans[i] = nums1[k++];
           }
           else{
            ans[i] = nums2[p++];
           }
        }
        for(int i = 0;i<m+n;i++){
            nums1[i] = ans[i];
        }

        

        
    }
}