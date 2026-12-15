class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> res = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // Skip forest cells
                if (land[i][j] == 0) continue;
                
                // Skip if this cell is part of an already-detected farmland above or to the left
                if (i > 0 && land[i - 1][j] == 1) continue;
                if (j > 0 && land[i][j - 1] == 1) continue;

                int r2 = i;
                int c2 = j;

                // Expand downward to find the bottom boundary
                while (r2 + 1 < m && land[r2 + 1][j] == 1) {
                    r2++;
                }
                // Expand rightward to find the right boundary
                while (c2 + 1 < n && land[i][c2 + 1] == 1) {
                    c2++;
                }

                res.add(new int[]{i, j, r2, c2});
            }
        }

        return res.toArray(new int[res.size()][]);
    }
}