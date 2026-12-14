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

 class Pair{
    TreeNode root;
    int n;
    Pair(TreeNode r,int num){
        root=r;
        n=num;
    }
 }

class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        int ans=0;
        Queue<Pair> q=new LinkedList<>();
        q.offer(new Pair(root,0));
        while(!q.isEmpty()){
            int size=q.size();
            int min=q.peek().n;
            int max=0;
            for(int i=0;i<size;i++){
                Pair p=q.poll();
                TreeNode node=p.root;
                int id=p.n;
                if(node.left!=null){
                    q.offer(new Pair(node.left,(id-min)*2+1));
                }
                if(node.right!=null){
                    q.offer(new Pair(node.right,(id-min)*2+2));
                }
                max=id;
            }
            ans=Math.max(ans,max-min+1);
        }
        return ans;
    }
}