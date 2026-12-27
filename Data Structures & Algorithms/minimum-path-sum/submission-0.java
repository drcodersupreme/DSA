
class Solution {
    int dp[][];
    private int helper(int i, int j, int grid[][]) {

        if (i == 0 && j == 0) return grid[i][j];

        if (i < 0 || j < 0) return Integer.MAX_VALUE;

        if(dp[i][j] != 0) return dp[i][j];

        int up = helper(i-1, j, grid);
        int left = helper(i, j-1, grid);

        if (up != Integer.MAX_VALUE)
            up += grid[i][j];

        if (left != Integer.MAX_VALUE)
            left += grid[i][j];

        return dp[i][j] = Math.min(up, left);
    }

    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        dp = new int[m][n];

        return helper(m-1, n-1, grid);
    }
}
