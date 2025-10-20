public class Robot {
    public static void main(String[] args) {
        int[][] grid = {
            {5, 3, 2, 1},
            {1, 2, 10, 2},
            {4, 3, 1, 3},
            {2, 1, 2, 20}
        };
        int n = grid.length;
        int[][] dp = new int[n][n];
        char[][] path = new char[n][n];
        dp[0][0] = grid[0][0];
        for (int i = 1; i < n; i++) {
            dp[i][0] = dp[i-1][0] + grid[i][0];
            path[i][0] = 'U';
        }
        for (int j = 1; j < n; j++) {
            dp[0][j] = dp[0][j-1] + grid[0][j];
            path[0][j] = 'L';
        }
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < n; j++) {
                if (dp[i-1][j] > dp[i][j-1]) {
                    dp[i][j] = grid[i][j] + dp[i-1][j];
                    path[i][j] = 'U';
                } else {
                    dp[i][j] = grid[i][j] + dp[i][j-1];
                    path[i][j] = 'L';
                }
            }
        }
        System.out.println("Total Energi Maksimum: " + dp[n-1][n-1]);

        int i = n - 1, j = n - 1;
        java.util.List<String> jalur = new java.util.ArrayList<>();
        jalur.add("(" + i + "," + j + ")");
        while (i > 0 || j > 0) {
            if (path[i][j] == 'U') {
                i--;
            } else {
                j--;
            }
            jalur.add("(" + i + "," + j + ")");
        }
        java.util.Collections.reverse(jalur);
        System.out.println("Jalur terbaik: " + jalur);
    }
}
