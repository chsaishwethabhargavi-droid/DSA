class Solution {
    public int timeRequiredToBuy(int[] arr, int k) {
        Queue<Integer> q = new LinkedList<>();
        for(int i =0;i<arr.length;i++){
            q.add(i);
        }
        int count=0;
        while(!q.isEmpty()){
            int cur = q.poll();
            if(arr[cur]!=0){
                arr[cur]--;
                 count++;
                 q.add(cur);
            }
            if(cur==k&&arr[k]==0){
                return count;
            }
        }
        return 0;
    }
}