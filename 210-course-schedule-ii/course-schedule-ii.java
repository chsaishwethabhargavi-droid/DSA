class Solution {
    public int[] findOrder(int numCourses, int[][] ans) {
        ArrayList<Integer> al = new ArrayList<>();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<ans.length;i++){
            adj.get(ans[i][1]).add(ans[i][0]);
        }
        int[] arr = new int[adj.size()];
        for(int i=0;i<adj.size();i++){
            for(int j: adj.get(i)){
                arr[j]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i =0;i<arr.length;i++){
            if(arr[i]==0)
            q.add(i);
        }
        while(!q.isEmpty()){
            int node = q.poll();
            al.add(node);
            for(int i:adj.get(node)){
                arr[i]--;
                if(arr[i]==0){
                    q.add(i);
                }
            }
        }
        int[] af = new int[al.size()];
        if(al.size()!=numCourses){
            return new int[0];
        }
        for(int i =0;i<al.size();i++){
            af[i]=al.get(i);
        }
        return af;
    }
}