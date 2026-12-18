class Solution {
    public int largestSumAfterKNegations(int[] arr, int k) {
        Arrays.sort(arr);

        int sum=0;
        int i=0;
        while(i<arr.length && k>0 && arr[i]<0){
            arr[i]=-arr[i];
            k--;
            i++;
        }
        Arrays.sort(arr);
        if(k%2==1){
            arr[0]=-arr[0];
        }

        for(int x:arr){
            sum+=x;
        }

        return sum;
    }
}