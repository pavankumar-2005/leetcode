class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start, int end) {
        List<List<double[]>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0; i<edges.length; i++){
            int[] edge = edges[i];
            int u = edge[0];
            int v = edge[1];
            double wt = succProb[i];
            adj.get(u).add(new double[]{(double)v, wt});
            adj.get(v).add(new double[]{(double)u, wt});
        }
        double[] dist = new double[n];
        PriorityQueue<double[]> pq = new PriorityQueue<>((x,y) -> Double.compare(y[0], x[0]));
        for(int i=0; i<n; i++){
            dist[i] = 0;
        }
        dist[start] = 1;
        pq.offer(new double[]{1, start});
        while(!pq.isEmpty()){
            double[] a = pq.poll();
            double distance = a[0];
            int node = (int)a[1];
            for(double[] neigh : adj.get(node)){
                int v = (int) neigh[0];
                double wt = neigh[1];
                if(distance * wt > dist[v]){
                    dist[v] = distance * wt;
                    pq.offer(new double[]{dist[v], (double)v});
                } 
            }
        }
        return dist[end] == 0 ? 0 : dist[end];
    }
}