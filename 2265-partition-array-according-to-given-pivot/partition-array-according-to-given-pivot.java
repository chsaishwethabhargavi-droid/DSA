class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int[] ans = new int[nums.length];
        int id = 0;
        for(int i =0;i<nums.length;i++){
            if(nums[i]<pivot){
                ans[id]=nums[i];
                id++;
            }
        }
        for(int j =0;j<nums.length;j++){
                if(nums[j]==pivot){
                    ans[id]=nums[j];
                    id++;
                }
        }
        for(int k =0;k<nums.length;k++){
                if(nums[k]>pivot){
                    ans[id]=nums[k];
                    id++;
                }
            }
        return ans;
    }
}