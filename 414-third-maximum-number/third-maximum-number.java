class Solution {
    public int thirdMax(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        for(int i =0;i<nums.length;i++){
            hs.add(nums[i]);
        }
        Integer[] arr = hs.toArray(new Integer[0]);
        Arrays.sort(arr);
        if(arr.length>=3){
            return arr[arr.length-3];
        }
        return arr[arr.length-1];
    }
}