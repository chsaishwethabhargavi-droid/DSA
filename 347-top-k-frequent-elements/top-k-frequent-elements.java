class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i:nums){
            hm.put(i,hm.getOrDefault(i, 0) + 1);
        }
        List<Map.Entry<Integer, Integer>> l= new ArrayList<>(hm.entrySet());
         l.sort((a, b)->b.getValue()-a.getValue());
        int[] arr = new int[k];
        for(int i=0;i<k;i++){
            arr[i]=l.get(i).getKey();
        }
        return arr;
    }
}