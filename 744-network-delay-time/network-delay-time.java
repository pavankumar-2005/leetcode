class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for(int i=0; i<n+1; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge : times){
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];
            adj.get(u).add(new int[]{v, wt});
        }
        int[] dist = new int[n+1];
        PriorityQueue<int[]> pq = new PriorityQueue<>((x,y) -> Integer.compare(x[0], y[0]));
        for(int i=1; i<n+1; i++){
            dist[i] = Integer.MAX_VALUE;
        }
        dist[k] = 0;
        pq.offer(new int[]{0, k});
        while(!pq.isEmpty()){
            int[] a = pq.poll();
            int distance = a[0];
            int node = a[1];
            for(int[] neigh : adj.get(node)){
                int v = neigh[0];
                int wt = neigh[1];
                if(distance + wt < dist[v]){
                    dist[v] = distance + wt;
                    pq.offer(new int[]{dist[v], v});
                }
            }
        }
        boolean flag = true;
        int min = 0;
        for(int i=1; i<n+1; i++){
            if(dist[i] == Integer.MAX_VALUE){
                flag = false;
                break;
            }
            min = Math.max(min, dist[i]);   
        }
        return flag == false ? -1 : min;
    }
}