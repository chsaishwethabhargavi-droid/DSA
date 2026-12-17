class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        // int l =0;
        // int r=k-1;
        
        // ArrayList<Integer> al = new ArrayList<>();
        // if(k==1){
        //     return nums;
        // }
        // while(r<nums.length){
        //     int max=Integer.MIN_VALUE;
        //     for(int i=l;i<=r;i++){
        //         max=Math.max(max,nums[i]);
        //     }
        //     al.add(max);
        //     l++;
        //     r++;
        // }
        // int[] ans = new int[al.size()];
        // for(int i=0;i<al.size();i++){
        //     ans[i]=al.get(i);
        // }
        // return ans;

        // PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        // for(int i =0;i<k;i++){
        //     pq.add(nums[i]);
        // }
        // int[] ans=new int[nums.length-k+1];
        // for(int i =0;i<nums.length-i;i++){
        //     ans[i]=pq.peek();
        //     pq.remove(nums[i]);
        //     if(i+k<nums.length)
        //     pq.add(i+k);
        // }
        // return ans;


        
        Deque<Integer> q=new LinkedList<>();
        int ans[]=new int[nums.length-k+1];
        int j=0;
        for(int i=0;i<nums.length;i++){
            while(!q.isEmpty()&&q.peekFirst()<=i-k){
                q.pollFirst();
            }
            while(!q.isEmpty()&&nums[q.peekLast()]<nums[i]){
                q.pollLast();
            }
            q.offerLast(i);
            if(i>=k-1){
                ans[j++]=nums[q.peekFirst()];
            }
        }
        return ans;
    }
}