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
    public void inOrder(TreeNode t){
        if( t== null) return;
        inOrder(t.left);
        al.add(t.val);
        inOrder(t.right);
    }
    public boolean isValidBST(TreeNode root) {
        al = new ArrayList<>();
        inOrder(root);
        int n = al.size();
        for(int i = 1; i < n ; i++){
            if(al.get(i) <= al.get(i - 1)) return false;
        }
        return true;
    }
}