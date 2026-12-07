class Solution {
    public int maxSubArray(int[] nums) {
        int m =Integer.MIN_VALUE;
        int sum=0;
        for(int i =0;i<nums.length;i++){
            sum =Math.max(nums[i],sum+nums[i]);
             m= Math.max(m,sum);
        }
        return m;
    }
}