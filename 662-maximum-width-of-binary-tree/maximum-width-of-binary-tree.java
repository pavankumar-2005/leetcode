/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    private static class Pair{
        TreeNode node;
        long idx;
        Pair(TreeNode node, long idx){
            this.node = node;
            this.idx = idx;
        }
    }
    public int widthOfBinaryTree(TreeNode root) {
        if(root == null) return 0;
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 0L));
        int maxWidth = 0;
        while(!q.isEmpty()){
            int size = q.size();
            long minIdx = q.peek().idx;
            long firstIdx = 0;
            long lastIdx = 0;
            for(int i=0; i<size; i++){
                Pair cur = q.poll();
                TreeNode node = cur.node;
                long normIdx = cur.idx - minIdx;
                if(i == 0)firstIdx = normIdx;
                if(i == size-1)lastIdx = normIdx;
                if(node.left != null){
                    q.offer(new Pair(node.left, 2 * normIdx + 1));
                }
                if(node.right != null){
                    q.offer(new Pair(node.right, 2 * normIdx + 2));
                }
            }
            int curWidth = (int)(lastIdx - firstIdx + 1);
            maxWidth = Math.max(curWidth, maxWidth);
        }
        return maxWidth;
    }
}