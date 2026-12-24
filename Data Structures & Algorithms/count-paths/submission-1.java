class Solution {
    public int uniquePaths(int m, int n) {
        return paths(0, 0, m, n, new int[m][n]);
    }

    private int paths(int i, int j, int m, int n, int[][] memo) {
        if(m == i || j == n) {
            return 0;
        }
        if(i == m - 1 || j == n - 1) {
            return 1;
        }
        if(memo[i][j] != 0) return memo[i][j];
        memo[i][j] = paths(i + 1, j, m, n, memo) + paths(i, j+1, m, n, memo);
        return memo[i][j];
    }
}
