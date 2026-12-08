class Solution {
    public int maxProduct(int[] nums) {
        int ans=Integer.MIN_VALUE;

        int currMax=1,currMin=1;

        for(int n:nums){
            int x=currMax*n;

            currMax=Math.max(x,Math.max(currMin*n,n));
            currMin=Math.min(x,Math.min(currMin*n,n));

            ans=Math.max(ans,currMax);
        }

        return ans;
    }
}