class Solution {
    public boolean dfs(List<Integer>[] graph, int u, int v, int n, boolean[] vis){
        if(u == v) return true;
        vis[u] = true;
        for(int neigh : graph[u]){
            if(!vis[neigh] && dfs(graph, neigh, v, n, vis)) return true;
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
            boolean[] vis = new boolean[n + 1];
            if(dfs(graph, u, v, n, vis)){
                return edge;
            }
            graph[u].add(v);
            graph[v].add(u);
        }
        return new int[0];
    }
}