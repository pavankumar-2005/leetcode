class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int fc = 0;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 2)q.offer(new int[]{i,j});
                else if(grid[i][j] == 1)fc++;
            }
        }
        if(fc == 0) return 0;
        int t = 0;
        int[] dr = {0, -1, 0, 1};
        int[] dc = {-1, 0, 1, 0};
        while(!q.isEmpty()){
            int sz = q.size();
            while(sz-- > 0){
                int[] a = q.poll();
                int r = a[0];
                int c = a[1];
                for(int i=0; i<4; i++){
                    int nr = r + dr[i];
                    int nc = c + dc[i];
                    if(nr >= 0 && nc >= 0 && nr < m && nc < n){
                        if(grid[nr][nc] == 1){
                            grid[nr][nc] = 2;
                            fc--;
                            q.offer(new int[]{nr, nc});
                        }
                    }
                }
            }
            t++;
            if(fc == 0) break;
        }
        return fc == 0 ? t : -1;
    }
}