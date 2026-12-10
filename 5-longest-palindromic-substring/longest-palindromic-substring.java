class Solution {
    public String longestPalindrome(String s) {
        if(s.length()==1){
            return s;
        }
        String ans =s.substring(0,1);
        int max=1;
      for(int i=0;i<s.length();i++){
        for(int j =s.length()-1;j>i;j--){
            if(s.charAt(i)==s.charAt(j)){
                String b = s.substring(i,j+1);
                String reversed = new StringBuilder(b).reverse().toString();
                if(b.equals(reversed)){
                    if(b.length()>max){
                        max=b.length();
                        ans = b;
                    }
                }
            }
        }
      }
      return ans;  
    }
}