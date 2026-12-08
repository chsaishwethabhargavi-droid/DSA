
class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int maxSum = 0;
        int minSum = 0;
        int max = 0;
        int min = 0;
        for (int i = 0; i < nums.length; i++) {
            maxSum = Math.max(nums[i], maxSum + nums[i]);
            max = Math.max(max, maxSum);
            minSum = Math.min(nums[i], minSum + nums[i]);
            min = Math.min(min, minSum);
        }
        return Math.max(max, Math.abs(min));
    }
}
