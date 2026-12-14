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
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root==null) return null;
        if(root.val==key) return delete(root);

        TreeNode temp=root;
        while(root!=null){
            if(root.val>key){
                if(root.left!=null && root.left.val==key){
                    root.left=delete(root.left);
                }
                else{
                    root=root.left;
                }
            }
            else{
                if(root.right!=null && root.right.val==key){
                    root.right=delete(root.right);
                }
                else{
                    root=root.right;
                }
            }
        }
        return temp;
    }

    public TreeNode delete(TreeNode root){
        if(root.left==null) return root.right;
        if(root.right==null) return root.left;
        TreeNode lTree=root.left;
        TreeNode lastLeft=findLeft(root.right);
        lastLeft.left=lTree;
        return root.right;
    }

    public TreeNode findLeft(TreeNode root){
        if(root.left==null) return root;

        return findLeft(root.left);
    }
}