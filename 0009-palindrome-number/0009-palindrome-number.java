class Solution {
    public boolean isPalindrome(int x) {
        if(x<0)return false;
        int[] arr  = new int[10];
        int i=0;
        while(x>0){
            arr[i] = x%10;
            x = x/10;
            i++;
        }
        int left =0;
        int right = i-1;
        while(left <=right){
            if(arr[left] !=arr[right]){
                return false;
            }
            left ++;
            right--;
        }
        return true;
        
        
    }
}