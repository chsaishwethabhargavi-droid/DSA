class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b)->(a[0]-b[0]));
        int st =intervals[0][0];
        int ed = intervals[0][1];
        int count=0;
        // while(i<intervals.length){
        //     if(intervals[i][0]<ed){
        //         count++;
        //         i=i+2;
        //     }
        //     ed=intervals[i][1];
        // }
        for(int i =1;i<intervals.length;i++){
            if(intervals[i][0]<ed){
                count++;
                ed=Math.min(ed,intervals[i][1]);
            }
            else
            ed=intervals[i][1];
        }
        return count;
    }
}