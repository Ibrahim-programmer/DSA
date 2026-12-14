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
    public int maxDepth(TreeNode t){
        if(t == null){
            return 0;
        } 
        return 1 + Math.max(maxDepth(t.left), maxDepth(t.right));
    }
    public int diameterOfBinaryTree(TreeNode root) {
        Stack<TreeNode> s = new Stack<>();
        s.push(root);
        int max = -101;
    
        while(!s.isEmpty()){
            int rightHeight = 0;
            int leftHeight = 0;
            TreeNode t = s.pop();
            if(t.right != null)    {
                s.push(t.right);
                rightHeight = maxDepth(t.right);
            }  
            if(t.left != null) {    
                s.push(t.left); 
                leftHeight = maxDepth(t.left);
            }
            max = Math.max(max, leftHeight + rightHeight + 1);
        }
        return max -1 ;
    }
}