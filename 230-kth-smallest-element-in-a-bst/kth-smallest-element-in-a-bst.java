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
    int c = 0;
    int tar = -1;
    public int kthSmallest(TreeNode root, int k) {
        boolean val = inOrder(root,k);
        if(val) return tar;
        return -1;
    }
    public boolean inOrder(TreeNode t, int k){
        if( t== null) return false;
        if(inOrder(t.left,k)) return true;
        c ++;
        if(c == k){
            tar = t.val; 
            return true;
        }
        if(inOrder(t.right,k)) return true;
        return false;
    }
}