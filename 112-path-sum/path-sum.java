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
    public void helper(TreeNode root,int sum, ArrayList<Integer> al ){
        if(root == null) return;
        if(root.left == null && root.right == null){
            al.add(sum + root.val);
            return;
        }
        // sum += root.val;
        helper(root.left,sum + root.val, al); 
        helper(root.right,sum + root.val, al); 
    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root == null) return false;
        ArrayList<Integer> al = new ArrayList<>();
        helper(root,0,al);
        for(Integer i : al){
            if(i == targetSum) return true;
        }
        return false;
    }
}