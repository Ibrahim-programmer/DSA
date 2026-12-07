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
    public int maxDepth(TreeNode root) {
        if(root == null) return 0;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int depth = 0;
        while( !q.isEmpty()){
            int n = q.size();
            for(int i = 0 ; i < n ; i++){
                TreeNode c = q.poll();
                if(c.left != null) q.offer(c.left);
                if(c.right != null) q.offer(c.right);
            }
            depth++;
        }
        return depth;
    }
}