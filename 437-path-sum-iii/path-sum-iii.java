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
    HashMap<Long,Integer> map=new HashMap<>();
    int ans=0;
    public int pathSum(TreeNode root, int targetSum) {
        map.put(0L, 1);
        path(root,targetSum,0L);
        return ans;
    }
    void path(TreeNode root,int targetSum,long sum){
        if(root==null) return;
        sum+=root.val;
        ans+=map.getOrDefault(sum-targetSum,0);
        map.put(sum,map.getOrDefault(sum,0)+1);
        path(root.left,targetSum,sum);
        path(root.right,targetSum,sum);
        map.put(sum,map.getOrDefault(sum,0)-1);
    }
}