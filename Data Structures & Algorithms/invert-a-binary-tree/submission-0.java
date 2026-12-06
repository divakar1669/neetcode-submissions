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


    void invert(TreeNode root , TreeNode left , TreeNode right){

        if(left == null && right==null){
            return;
        }
        

        TreeNode temp = root.right;
        root.right = root.left;
        root.left = temp;

        invert(root.left, root.left.left , root.right.right);

        invert(root.right, root.left.right , root.right.left);
    }
    
    public TreeNode invertTree(TreeNode root) {

        if(root == null){
            return root;
        }

        invert(root , root.left , root.right);

        return root;
        
    }
}
