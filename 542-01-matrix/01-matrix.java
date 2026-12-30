class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] dist = new int[m][n];
        Queue<int[]> q = new LinkedList<>();
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(mat[i][j] == 0) q.offer(new int[]{i,j});
                else dist[i][j] = -1;
            }
        }
        int[] dr = {0, -1, 0, 1};
        int[] dc = {-1, 0, 1, 0};
        while(!q.isEmpty()){
            int[] a = q.poll();
            int r = a[0];
            int c = a[1];
            for(int i=0; i<4; i++){
                int nr = r + dr[i];
                int nc = c + dc[i];
                if(nr >= 0 && nc >= 0 && nr < m && nc < n){
                    if(dist[nr][nc] == -1){
                        dist[nr][nc] = dist[r][c] + 1;
                        q.offer(new int[]{nr, nc});
                    }
                }
            }
        }
        return dist;
    }
}