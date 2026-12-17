class Solution {
    public int searchInsert(int[] nums, int target) {
        int f = 0;
        int l = nums.length-1;
        while(f<=l){
            int m = (l+f)/2;
            if(target==nums[m]){
                return m;
            } 
            if(target<nums[m]){
                l=m-1;
                
            }
            else{
                f=m+1; 
            }
        }
        return f;
    }
}