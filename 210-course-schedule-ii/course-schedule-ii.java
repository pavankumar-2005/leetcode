class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<numCourses; i++){
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[numCourses];
        for(int[] pre : prerequisites){
            int course = pre[0];
            int prereq = pre[1];
            adj.get(prereq).add(course);
            indegree[course]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i<numCourses; i++){
            if(indegree[i] == 0) q.offer(i);
        }
        int idx = 0;
        int[] res = new int[numCourses];
        while(!q.isEmpty()){
            int cur = q.poll();
            res[idx++] = cur;
            for(int neigh : adj.get(cur)){
                indegree[neigh]--;
                if(indegree[neigh] == 0) q.offer(neigh);
            }
        }
        return idx == numCourses ? res : new int[0];
    }
}