class Solution {
    int find(String s, String t, int i ,int j,int[][] memo){
    if(i>=s.length()||j>=t.length()){
        return 0;
    }
    if(memo[i][j]!=-1){
        return memo[i][j];
    }
    if(s.charAt(i)==t.charAt(j)){
        return memo[i][j]=1+find(s,t,i+1,j+1,memo);
    }
    return memo[i][j]=Math.max(find(s,t,i+1,j,memo),find(s,t,i,j+1,memo));

    }
    public int minDistance(String s, String t) {
        int[][] memo = new int[s.length()][t.length()];
        for(int i =0;i<s.length();i++){
            Arrays.fill(memo[i],-1);
        }
       return s.length() + t.length() - 2*find(s, t, 0, 0,memo);
    }
}

        // int i =0;
        // int j =0;
        // int count =0;
        // if(s.length()>=t.length()){
        // while(i<s.length()&&j<t.length()){
        //     if(s.charAt(i)!=t.charAt(j)){
        //         i++;
        //     }
        //     else{
        //         i++;
        //         count++;
        //         j++;
        //     }
        // }
        // }
        // else{
        //      i=0;
        //      j =0;
        //     while(i<t.length()&&j<s.length()){
        //     if(t.charAt(i)!=s.charAt(j)){
        //         i++;
        //     }
        //     else{
        //         i++;
        //         count++;
        //         j++;
        //     }
        // }
        // }
        // return (s.length()-count)+(t.length()-count);