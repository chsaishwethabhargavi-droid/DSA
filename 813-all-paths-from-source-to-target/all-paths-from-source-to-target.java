class Solution {
    Boolean vis[];
    List<List<Integer>> ans = new ArrayList<>();
    void dfs(ArrayList<ArrayList<Integer>> adj, int dest,Boolean[] vis, int node,ArrayList<Integer> al){
        al.add(node);
        
        if(node==dest){
            ans.add(new ArrayList<>(al));
        }
        vis[node]=true;
        for(int i:adj.get(node)){
            dfs(adj,dest,vis,i,al);
        }
        al.remove(al.size()-1);
    }
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        int source = 0;
        int destination = graph.length-1;
        int n =graph.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        ArrayList<Integer> al = new ArrayList<>();
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0; i < graph.length; i++){
             for(int j =0;j<graph[i].length;j++){
                adj.get(i).add(graph[i][j]);
             }
        }
        Boolean[] vis = new Boolean[n];
        dfs(adj,destination,vis,source,al);
        
        return ans;
    }
}