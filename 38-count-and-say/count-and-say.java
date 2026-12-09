class Solution {
    public String countAndSay(int n) {
        String s ="1";
        if(n==1){
            return "1";
        }
        for(int i =1;i<n;i++){
            String a = "";
            int count =0;
            int l =0;
            int r=0;
            while(r<s.length()){
                if(s.charAt(l)==s.charAt(r)){
                    count++;
                    r++;
                }
                else{
                    a=a+count+s.charAt(l);
                    count=0;
                    l=r;
                }
            }
            a=a+count+s.charAt(l);
            s=a;
        }
        return s;
    }
}