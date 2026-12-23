class Solution {
    List<TreeNode> list=new ArrayList<>();
    public TreeNode balanceBST(TreeNode root) {
        if(root==null) return root;
        inorder(root);
        return buildTree(0,list.size()-1);
    }

    void inorder(TreeNode root){
        if(root==null) return;
        inorder(root.left);
        list.add(root);
        inorder(root.right);
    }

    TreeNode buildTree(int l,int r){
        if(l>r) return null;
        int mid=l+(r-l)/2;
        TreeNode root=list.get(mid);
        root.left=buildTree(l,mid-1);
        root.right=buildTree(mid+1,r);
        return root;
    }
}