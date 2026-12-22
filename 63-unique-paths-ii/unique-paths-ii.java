class Solution {
    int fun(int m, int n, int i, int j, int[][] o, int[][] memo) {
        if(i >= m || j >= n) {
            return 0;
        }
        if(o[i][j] == 1) {
            return 0;
        }
        if(i == m-1 && j == n-1) {
            return 1;
        }
        if(memo[i][j] != -1) {
            return memo[i][j];
        }

        int right = fun(m, n, i, j+1, o, memo);
        int down = fun(m, n, i+1, j, o, memo);

        memo[i][j] = right + down;
        return memo[i][j];
    }

    public int uniquePathsWithObstacles(int[][] o) {
        int m = o.length;
        int n = o[0].length;
        int[][] memo = new int[m][n];

        for(int i = 0; i < m; i++) {
            Arrays.fill(memo[i], -1);
        }

        return fun(m, n, 0, 0, o, memo);
    }
}