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
    List<List<Integer>> ans = new ArrayList<>();
    public void path(TreeNode root, int targetSum,int sum,List<Integer> al){
        if(root == null){
            return;
        }
        al.add(root.val);
        sum += root.val;
        if(root.left == null && root.right == null ){
            if(sum == targetSum)
            ans.add(new ArrayList<>(al));
        }
        else{
            path(root.left,targetSum,sum , al);
            path(root.right,targetSum,sum , al);
        }
        al.remove(al.size() - 1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        ans = new ArrayList<>();
        List<Integer> al = new ArrayList<>();
        path(root,targetSum,0,al);
        return ans;
    }
}