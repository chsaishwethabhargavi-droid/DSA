class Solution {
    public boolean checkInclusion(String p, String s) {
        int[] arr = new int[26];
        List<Integer> al = new ArrayList<>();
        for(int i =0;i<p.length();i++){
            arr[p.charAt(i)-'a']++;
        }
        int l=0;
        int r =p.length()-1;
        while(r<s.length()){
            int temp[] = arr.clone();
            for(int i=l;i<=r;i++){
                temp[s.charAt(i)-'a']--;
            }
            int count =0;
            for(int i=0;i<26;i++){
                if(temp[i]==0){
                    count++;
                }
            }
            if(count==26){
                return true;
            }
            l++;
            r++;
        }
        return false;
    }
}