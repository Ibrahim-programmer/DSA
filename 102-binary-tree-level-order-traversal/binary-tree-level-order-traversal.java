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
    public List<List<Integer>> levelOrder(TreeNode root) {
        if(root == null) return new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        Queue<TreeNode>  q= new LinkedList<>();
        TreeNode temp = root;
        q.add(temp);
        while(!q.isEmpty()){
            List<Integer> al = new ArrayList<>();
            int n = q.size();
            for(int i = 0 ; i < n ; i++){
                TreeNode c = q.poll();
                al.add(c.val);
                if(c.left != null) q.add(c.left);
                if(c.right != null) q.add(c.right);
            }
            ans.add(al);
        }
        return ans;
    }
}