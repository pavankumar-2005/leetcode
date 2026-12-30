/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node == null) return null;
        Map<Node, Node> mp = new HashMap<>();
        Queue<Node> q = new LinkedList<>();
        Node newNode = new Node(node.val);
        q.offer(node);
        mp.put(node, newNode);
        while(!q.isEmpty()){
            Node cur = q.poll();
            Node clonedCur = mp.get(cur);
            for(Node n : cur.neighbors){
                if(mp.containsKey(n)){
                    clonedCur.neighbors.add(mp.get(n));
                }
                else{
                    mp.put(n, new Node(n.val));
                    clonedCur.neighbors.add(mp.get(n));
                    q.offer(n);
                }
            }
        }
        return newNode;
    }
}