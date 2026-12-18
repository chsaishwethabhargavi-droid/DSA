class Solution {
    public int latestTimeCatchTheBus(int[] b, int[] p, int cap) {
    //     Arrays.sort(b);
    //     Arrays.sort(p);
    //     int i =0;
    //     int j =0;
    //     int n =cap;

    //     if(b.length==1&&p.length==1){
    //         if(cap==1){
    //             return p[0]-1;
    //         }
    //         else{
    //             if(p[0]+1>=b[0]){
    //                 return p[0]+1;
    //             }else{
    //                 return p[0]-1;
    //             }
    //         }
            
    //     }
    //     while(i<b.length&&j<p.length){
    //         // if(i==b.length-1&&cap>0){
    //         //     break;
    //         // }
    //         // if(b[i]>=p[j]&&cap>0){
    //         //     j++;
    //         //     cap--;
    //         // }
    //         // else{
    //         //     i++;
    //         //     cap=n;
    //         // }
    //         while(j<p.length && p[j]<=b[i] && cap>0){
    //             j++;
    //             cap--;
    //         }
    //         cap=n;
    //         i++;
    //     }int m =j;
    //     cap=n;
    //     for(int f=j+1;f<p.length;f++){
    //         if(cap>0&&p[f]-1==p[f-1]){
    //             cap--;
    //         }
    //         else{
    //             return p[f]-1;
    //         }
    //     }
    //     return p[m]-1;
    //     class Solution {
    // public int latestTimeCatchTheBus(int[] b, int[] p, int cap) {
        Arrays.sort(b);
        Arrays.sort(p);
        int i = 0;
        int j = 0;
        int n = cap;

        while(i < b.length && j < p.length) {
            while(j < p.length && p[j] <= b[i] && cap > 0) {
                j++;
                cap--;
            }
            if(i == b.length-1) {
                break;
            }
            cap = n;
            i++;
        }

        int ans;

        if(cap > 0) {
            ans = b[b.length-1];
        }
        else {
            ans = p[j-1];
        }

        for(int f = j-1; f >= 0; f--) {
            if(p[f] == ans) {
                ans--;
            }
        }

        return ans;
    }
}