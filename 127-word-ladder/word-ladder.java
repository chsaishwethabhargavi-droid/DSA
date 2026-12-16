class Solution{
    public int ladderLength(String beg,String end,List<String> word){
        int c=1;
        Queue<String> q=new LinkedList<>();
        HashSet<String> hs=new HashSet<>(word);
        q.add(beg);
        while(!q.isEmpty()){
            int n=q.size();
            for(int i=0;i<n;i++){
                String curr=q.poll();
                if(curr.equals(end))return c;
                char arr[]=curr.toCharArray();
                for(int j=0;j<curr.length();j++){
                    char ch=arr[j];
                    for(char k='a';k<='z';k++){
                        arr[j]=k;
                        String mod=new String(arr);
                        if(hs.contains(mod)){
                            q.add(mod);
                            hs.remove(mod);
                        }
                    }
                    arr[j]=ch;
                }
            }
            c++;
        }
        return 0;
    }
}