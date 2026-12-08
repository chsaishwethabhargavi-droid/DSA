class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int[] arr = new int[s.length()];
        for(int i =0;i<shifts.length;i++){
            int st = shifts[i][0];
            int ed = shifts[i][1];
            if(shifts[i][2]==0){
                for(int j =st;j<=ed;j++){
                    arr[j]-=1;
                }
            }
            else{
                for(int k =st;k<=ed;k++){
                    arr[k]+=1;
                }
            }
        }
        StringBuilder ans = new StringBuilder();
        for(int i = 0; i < s.length(); i++){
        int num = s.charAt(i) - 'a';
        num = (num + arr[i] % 26 + 26) % 26;
        ans.append((char)(num + 'a'));
    }
    return ans.toString();
    }
}