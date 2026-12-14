public class LCS_searcher {

    public static int findLcsLength(String first, String second) {
        if (first == null || second == null || first.isEmpty() || second.isEmpty()) {
            return 0;
        }

        int n = first.length();
        int m = second.length();
        int[][] item = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            char c1 = first.charAt(i - 1);
            for (int j = 1; j <= m; j++) {
                char c2 = second.charAt(j - 1);
                if (c1 == c2) {
                    item[i][j] = item[i - 1][j - 1] + 1;
                } else {
                    item[i][j] = Math.max(item[i - 1][j], item[i][j - 1]);
                }
            }
        }

        return item[n][m];
    }
}