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
    List<Integer> al;
    public void inOrder(TreeNode n){
        if(n == null) return;
        inOrder(n.left);
        al.add(n.val);
        inOrder(n.right);
    }
    public int kthSmallest(TreeNode root, int k) {
        al = new ArrayList<>();
        inOrder(root);
        return al.get(k - 1);
    }
}