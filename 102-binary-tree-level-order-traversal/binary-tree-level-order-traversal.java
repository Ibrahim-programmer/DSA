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
            List<TreeNode> t = new ArrayList<>();
            while(!q.isEmpty()){
                TreeNode c = q.poll();
                al.add(c.val);
                t.add(c);
            }
            ans.add(al);
            for(TreeNode i : t){
                if(i.left != null) q.offer(i.left);
                if(i.right != null) q.offer(i.right);
            }
        }
        return ans;
    }
}