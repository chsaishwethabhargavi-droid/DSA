class Solution {
    public String customSortString(String order, String s) {
        StringBuilder sb = new StringBuilder();
        for(int i =0;i<order.length();i++){
            for(int j =0;j<s.length();j++){
                if(order.charAt(i)==s.charAt(j)){
                    sb.append(s.charAt(j));
                }
            }
        }
        int i =0;
        while(i<s.length()){
            if(order.indexOf(s.charAt(i)) == -1){
                sb.append(s.charAt(i));
            }
            i++;
        }
        return sb.toString();
    }
}