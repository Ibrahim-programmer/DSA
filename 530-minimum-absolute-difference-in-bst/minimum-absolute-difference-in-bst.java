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
    public void inOrder(TreeNode root){
        if(root == null){
            return;
        }
        inOrder(root.left);
        al.add(root.val);
        inOrder(root.right);
    }
    public int getMinimumDifference(TreeNode root) {
        al = new ArrayList<>();
        inOrder(root);
        int i = al.size() - 1;
        int min = Integer.MAX_VALUE;
        for(; i >= 1; i--){
            min = Math.min(min, al.get(i) - al.get( i - 1));
        }
        return min;
    }
}