class Solution {
    public int countSubstrings(String s) {
        if(s.length()==1){
            return s.length();
        }
        String ans =s.substring(0,1);
        int max=1;
        int count = s.length();
      for(int i=0;i<s.length();i++){
        for(int j =s.length()-1;j>i;j--){
            if(s.charAt(i)==s.charAt(j)){
                String b = s.substring(i,j+1);
                String reversed = new StringBuilder(b).reverse().toString();
                if(b.equals(reversed)){
                    count++;
                }
            }
        }
      }
      return count;
    }
}