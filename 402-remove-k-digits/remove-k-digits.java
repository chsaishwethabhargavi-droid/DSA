class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Integer> st = new Stack<>();
        int i=0;
            while(i<num.length()){
                int n =num.charAt(i)-'0';
                while(!st.isEmpty()&&n<st.peek()&&k>0){
                    k--;
                    st.pop();
                }
                st.push(n);
                i++;
            }
            while(k>0){
                st.pop();
                k--;
            }
        String ans ="";
        while(!st.isEmpty()){
            ans=ans+st.pop();
        }
        StringBuilder sb = new StringBuilder();
        for(int f=0;f<ans.length();f++){
            sb.append(ans.charAt(f));
        }
        ans = sb.reverse().toString();
        if(ans.length()>1){
            ans = ans.replaceFirst("^0+", "");
        }
        if(ans.length()==0){
            ans="0";
            return ans;
        }
        return ans;
    }
}