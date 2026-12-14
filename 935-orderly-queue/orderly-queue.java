class Solution {
    public String orderlyQueue(String s, int k) {
        if(k==1){
        String ans = s;
        int i=1;
        int n =s.length();
        s=s+s;
        int r = s.length()-1;
        while(i<n){
            String s2=s.substring(i,i+n);
            int cmp = ans.compareTo(s2);
            if(cmp>0){
                ans=s2;
            }
            i++;
        }
        return ans;
        }
        char[] ch = s.toCharArray();
        Arrays.sort(ch);
        String ans = new String(ch);
        return ans;
    }
}