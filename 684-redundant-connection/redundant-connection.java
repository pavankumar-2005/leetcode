class Solution {
    public boolean bfs(List<Integer>[] graph, int u, int v, int n){
        boolean[] vis = new boolean[n + 1];
        Queue<Integer> q = new LinkedList<>();
        q.offer(u);
        vis[u] = true;
        while(!q.isEmpty()){
            int cur = q.poll();
            if(cur == v) return true;
            vis[cur] = true;
            for(int neigh : graph[cur]){
                if(!vis[neigh]){
                    vis[neigh] = true;
                    q.offer(neigh);
                }
            }
        }
        return false;
    }
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        List<Integer>[] graph = new ArrayList[n+1];
        for(int i=1; i<=n; i++){
            graph[i] = new ArrayList<>();
        }
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            if(bfs(graph, u, v, n)){
                return edge;
            }
            graph[u].add(v);
            graph[v].add(u);
        }
        return new int[0];
    }
}