
class Solution {
    int dp[][];
    private int helper(int i, int j, char mat[][]) {

        if(i < 0 || j < 0) return 0;

        if(mat[i][j] == '0') return 0;

        if(i == 0 || j == 0) return 1;

        if(dp[i][j] != 0) return dp[i][j];

        int top = helper(i-1, j, mat);
        int left = helper(i, j-1, mat);
        int diagonal = helper(i-1, j-1, mat);

        return dp[i][j] = 1 + Math.min(top, Math.min(left, diagonal));
    }

    public int maximalSquare(char[][] matrix) {

        int m = matrix.length;
        int n = matrix[0].length;
        dp = new int[m][n];
        int maxi = 0;

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                maxi = Math.max(maxi, helper(i, j, matrix));
            }
        }

        return maxi * maxi;
    }
}
