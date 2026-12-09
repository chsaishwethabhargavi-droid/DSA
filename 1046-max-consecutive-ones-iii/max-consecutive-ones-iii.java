class Solution {
    public int longestOnes(int[] nums, int k) {
        int l=0;
        int r=0;
        int cz=0;
        int max=0;
        while(r<nums.length){
            if(nums[r]==0){
                cz++;
                r++;
            }
            else{
            r++;
            }
            while(cz>k){
                if(nums[l]==0){
                    cz--;
                    l++;
                }
                else{
                l++;
                }
            }
            max = Math.max(max,r-l);  
        }
        return max;
    }
}