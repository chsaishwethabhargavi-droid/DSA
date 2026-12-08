class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] arr = new int[n];
        for(int i =0;i<bookings.length;i++){
            int st = bookings[i][0]-1;
            int ed = bookings[i][1]-1;
            int in = bookings[i][2];
            for(int j =st;j<=ed;j++){
                arr[j]+=in;
            }
        }
        return arr;
    }
}