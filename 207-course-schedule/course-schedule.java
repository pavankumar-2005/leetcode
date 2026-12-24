class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<numCourses; i++){
            adj.add(new ArrayList<>());
        }
        int[] indegree = new int[numCourses];
        for(int edge[] : prerequisites){
            int course = edge[0];
            int prereq = edge[1];
            adj.get(prereq).add(course);
            indegree[course]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0; i<numCourses; i++){
            if(indegree[i] == 0)q.offer(i);
        }
        int count = 0;
        while(!q.isEmpty()){
            int course = q.poll();
            count++;
            for(int neigh : adj.get(course)){
                indegree[neigh]--;
                if(indegree[neigh] == 0)q.offer(neigh);
            }
        }
        return count == numCourses;
    }
}