class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new ArrayDeque<>();
        int fresh = 0;
        int time = 0;

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 2){
                    q.offer(new int[]{i,j});
                }
                if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }

        while(!q.isEmpty() && fresh > 0){
            int size = q.size();

            for(int k = 0; k < size; k++){
                int arr[] = q.poll();
                int i = arr[0];
                int j = arr[1];

                if(i+1 < grid.length && grid[i+1][j] == 1){
                    grid[i+1][j] = 2;
                    fresh--;
                    q.offer(new int[]{i+1,j});
                }

                if(j+1 < grid[0].length && grid[i][j+1] == 1){
                    grid[i][j+1] = 2;
                    fresh--;
                    q.offer(new int[]{i,j+1});
                }

                if(i-1 >= 0 && grid[i-1][j] == 1){
                    grid[i-1][j] = 2;
                    fresh--;
                    q.offer(new int[]{i-1,j});
                }

                if(j-1 >= 0 && grid[i][j-1] == 1){
                    grid[i][j-1] = 2;
                    fresh--;
                    q.offer(new int[]{i,j-1});
                }
            }

            time++;
        }

        return fresh == 0 ? time : -1;
    }
}