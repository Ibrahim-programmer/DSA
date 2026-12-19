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
    TreeNode p = null;
    public TreeNode search(TreeNode t,int k){
        if(t == null) return null;
        if(t.val == k){
            return t;
        }
        p = t;
        if(t.val < k){
            return search(t.right,k);
        }
        return search(t.left,k);
    }
    public TreeNode rootDeletion(TreeNode r){
        if(r.left == null && r.right == null) return null;
        if(r.left == null && r.right != null) return r.right;
        if(r.left != null && r.right == null) return r.left;
        TreeNode root = r.right;
        p = root;
        r = r.left;
        while(p.left != null) p = p.left;
        p.left = r;
        return root;
    }
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null) return null;
        p = root;
        TreeNode t = search(root,key);
        if(t == null) return root;
        if(t == p){
           return rootDeletion(t);
        }
        if(t.left == null && t.right == null){
            if(p.left == t) p.left = null;
            else p.right = null;
            return root;
        }
        if(t.left == null && t.right != null){
            if(p.left == t) p.left = t.right;
            else p.right = t.right;
            return root;
        }
        if(t.left != null && t.right == null){
            if(p.left == t) p.left = t.left;
            else p.right = t.left;
            return root;
        }

        if(p.left == t){
            p.left = t.right;
            p = p.left;
        }
        else{
            p.right = t.right;
            p = p.right;
        }
        t = t.left;
        if(t == null) return root;
        while(p.left != null){
            p = p.left;
        }
        p.left = t;
        return root;
    }
    
}