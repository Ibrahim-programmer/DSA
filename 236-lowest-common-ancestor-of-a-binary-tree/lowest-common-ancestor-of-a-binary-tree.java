/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // if(root == null) return null;
        if(root == null || root == p || root == q){
            return root;
        }
        if(p.left == q || p.right == q) return p;
        if(q.left == p || q.right == p) return q;
        TreeNode leftN = lowestCommonAncestor(root.left,p,q);
        TreeNode rightN = lowestCommonAncestor(root.right,p,q);
        if(leftN != null && rightN != null){
            return root;
        }
        if(leftN != null){
            return leftN;
        }
        return rightN;
        

    }
}