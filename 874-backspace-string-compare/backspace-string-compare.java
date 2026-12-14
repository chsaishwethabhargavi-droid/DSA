class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> st = new Stack<>();
        for(int i =0;i<s.length();i++){
            if(s.charAt(i)!='#'){
                st.push(s.charAt(i));
            }
            else if(s.charAt(i)=='#'&&!st.isEmpty()){
                st.pop();
            }
        }
        String an = "";
        while(!st.isEmpty()){
            an=an+st.pop();
        }
        for(int i =0;i<t.length();i++){
            if(t.charAt(i)!='#'){
                st.push(t.charAt(i));
            }
            else if(t.charAt(i)=='#'&&!st.isEmpty()){
                st.pop();
            }
        }
        String as = "";
        while(!st.isEmpty()){
            as=as+st.pop();
        }
        if(an.equals(as)){
            return true;
        }
        return false;

    }
}