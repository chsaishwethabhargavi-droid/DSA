class Solution {
    public int[] singleNumber(int[] nums) {
        Arrays.sort(nums);
        int[] ans = new int[2];
        int i =0;
        int k =0;
        while(i<nums.length){
            
            if(i+1<nums.length&&nums[i+1]==nums[i]){
                i=i+2;
            }
            else{
                ans[k]=nums[i];
                k++;
                i++;
            }
        }
        return ans;
    }
}