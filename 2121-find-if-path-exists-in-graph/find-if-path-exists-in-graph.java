class Solution {
    void fun(ArrayList<ArrayList<Integer>> adj,boolean vis[],ArrayList<Integer> al , int start){
        if(vis[start]) return;
        vis[start]=true;
        al.add(start);
        for(int i :adj.get(start)){
            fun(adj,vis,al,i);
        }
    }
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0; i < edges.length; i++){
             int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        System.out.println(adj);
        ArrayList<Integer> al  = new ArrayList<>();
        boolean vis[] = new boolean[adj.size()];
        fun(adj,vis,al,source);
        if(vis[destination]&&vis[source]){
            return true;
        }
        return false;
        
    }
}