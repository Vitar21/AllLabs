public class RoguelikeSolver {

    public static Result solve(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] dp = new int[n][m];

        dp[0][0] = grid[0][0];

        for (int j = 1; j < m; j++) {
            dp[0][j] = dp[0][j - 1] + grid[0][j];
        }

        for (int i = 1; i < n; i++) {
            dp[i][0] = dp[i - 1][0] + grid[i][0];
        }

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]) + grid[i][j];
            }
        }

        StringBuilder path = new StringBuilder();
        int i = n - 1;
        int j = m - 1;

        while (i > 0 || j > 0) {
            if (i == 0) {
                path.append('R');
                j--;
            } else if (j == 0) {
                path.append('D');
                i--;
            } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                path.append('D');
                i--;
            } else {
                path.append('R');
                j--;
            }
        }

        return new Result(dp[n - 1][m - 1], path.reverse().toString());
    }
}