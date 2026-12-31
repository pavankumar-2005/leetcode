class Solution {
    public int[][] highestPeak(int[][] isWater) {
        int m = isWater.length;
        int n = isWater[0].length;
        Queue<int[]> q = new LinkedList<>();
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(isWater[i][j] == 1){
                    q.offer(new int[]{i,j});
                    isWater[i][j] = -1;
                }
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
                    if(isWater[nr][nc] == 0){
                        if(isWater[r][c] == -1){
                            isWater[nr][nc] = 0 + 1;
                        }
                        else{
                            isWater[nr][nc] = isWater[r][c] + 1;
                        }
                        q.offer(new int[]{nr, nc});
                    }
                }
            }
        }
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(isWater[i][j] == -1){
                    isWater[i][j] = 0;
                }
            }
        }
        return isWater;
    }
}