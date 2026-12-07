class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int m =Integer.MIN_VALUE;
        int sum=0;
        int total =0;
        int sum1=0;
        int m1=Integer.MAX_VALUE;
        for(int i =0;i<nums.length;i++){
            total+=nums[i];
            sum =Math.max(nums[i],sum+nums[i]);
             m= Math.max(m,sum);
             sum1 =Math.min(nums[i],sum1+nums[i]);
             m1= Math.min(m1,sum1);
        }
        if(m<0){
            return m;
        }
        return Math.max(total-m1,m);
    }
}