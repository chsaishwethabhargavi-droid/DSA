class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l =0;
        int r =0;
        int max =0;
        HashSet<Character> al = new HashSet<>();
        while(r<s.length()){
            if(!al.contains(s.charAt(r))){
                al.add(s.charAt(r));
                r++;
            }
            else{
                while(al.contains(s.charAt(r))){
                al.remove(s.charAt(l));
                l++;
                }
            }
            max = Math.max(max,r-l);
        }
        return max;
    }
}