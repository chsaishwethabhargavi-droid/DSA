class Solution {
    int parent[];
    
    public int[] findRedundantConnection(int[][] edges) {
        int[] ans = new int[2];
        ArrayList<Integer> al = new ArrayList<>();
        parent = new int[edges.length+1];
        int x =0;
        int y =0;
        for(int i =0;i<parent.length;i++){
            parent[i]=i;
       } 
       for(int i =0;i<edges.length;i++){
          x = edges[i][0];
          y = edges[i][1];
          if(find(x)==find(y)){
                ans[0]=x;
                ans[1]=y;
            }
            else{
                unionSet(x,y);
            }
       }
       return ans;
    }
    public int find(int x){
        if(x==parent[x]){
            return x;
        }
        return find(parent[x]);
    }
    public void unionSet(int x, int y) {
        int rootx= find(x);
        int rooty = find(y);
        if(rootx!=rooty){
            parent[rootx]=y;
        }
    }
}