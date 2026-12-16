/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        if(root == null) return "";
        StringBuffer al = new StringBuffer();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int n = q.size();
            for(int i = 0 ; i < n ; i++){
                TreeNode curr = q.poll();
                if(curr == null){
                    al.append("# ");
                    continue;
                }
                al.append(String.valueOf(curr.val) + " ");
                q.offer(curr.left);
                q.offer(curr.right);
                
            }
            
        }
        return al.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {

        int n = data.length();
        if(n == 0) return null;
        String arr[] = data.split(" ");
        int i = 1;
        TreeNode root = new TreeNode(Integer.parseInt(arr[0]));
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            TreeNode curr = q.poll();
            curr.left = arr[i].equals("#") ? null : new TreeNode(Integer.parseInt(arr[i]));
            i++;
            curr.right = arr[i].equals("#") ? null : new TreeNode(Integer.parseInt(arr[i]));;
            i++;
            if(curr.left != null) q.offer(curr.left);
            if(curr.right != null) q.offer(curr.right);
        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));