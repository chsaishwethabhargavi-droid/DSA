class Solution {
    public String decodeString(String s) {
        Stack<Integer> n = new Stack<>();
        Stack<StringBuilder> ch = new  Stack<>();
        int num= 0;
        StringBuilder cur = new StringBuilder();
        for(char chr:s.toCharArray()){
            if(Character.isDigit(chr)){
                num= num * 10+(chr-'0');
            }
            else if(chr=='['){
                n.push(num);
                ch.push(cur);
                num =0;
                cur = new StringBuilder();
            }
            else if(chr==']'){
                int k=n.pop();
                StringBuilder p = ch.pop();
                for(int i =0;i<k;i++){
                    p.append(cur);
                }
                cur=p;
            }
            else{
                cur.append(chr);
            }
        }
        return cur.toString();
    }
}