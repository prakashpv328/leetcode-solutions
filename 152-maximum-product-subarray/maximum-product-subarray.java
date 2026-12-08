class Solution {
    public int maxProduct(int[] nums) {
        int cmin=1,cmax=1,ans=Integer.MIN_VALUE;

        for(int n:nums){
            int p=n*cmax;
            cmax=Math.max(p,Math.max(n,n*cmin));
            cmin=Math.min(p,Math.min(n,n*cmin));
            ans=Math.max(ans,cmax);
        }
        return ans;
    }
}