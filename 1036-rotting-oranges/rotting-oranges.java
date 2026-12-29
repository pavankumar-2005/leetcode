class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int fc = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 2)
                    q.offer(new int[] { i, j });
                else if (grid[i][j] == 1)
                    fc++;
            }
        }
        if(fc == 0)return 0;
        int[] dr = { 0, -1, 0, 1 };
        int[] dc = { -1, 0, 1, 0 };
        int time = 0;
        while (!q.isEmpty()) {
            int sz = q.size();
            while (sz-- > 0) {
                int[] a = q.poll();
                int r = a[0];
                int c = a[1];
                for (int i = 0; i < 4; i++) {
                    int nr = r + dr[i];
                    int nc = c + dc[i];
                    if (nr >= 0 && nc >= 0 && nr < n && nc < m) {
                        if (grid[nr][nc] == 1) {
                            grid[nr][nc] = 2;
                            fc--;
                            q.offer(new int[] { nr, nc });
                        }
                    }
                }
            }
            time++;
            if(fc == 0)break;
        }
        // boolean flag = true;
        // for (int i = 0; i < n; i++) {
        //     for (int j = 0; j < m; j++) {
        //         if (grid[i][j] == 1) {
        //             flag = false;
        //             break;
        //         }
        //     }
        // }
        return fc != 0 ? -1 : time;
    }
}