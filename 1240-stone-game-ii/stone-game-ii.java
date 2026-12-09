class Solution {
    int dp[][];
    int suffix[];
    public int stoneGameII(int[] piles) {
        int n=piles.length;
        suffix=new int[n+1];

        for(int i=n-1;i>=0;i--){
            suffix[i]=piles[i]+suffix[i+1];
        }

        dp=new int[n][n+1];

        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }

        return solve(piles,n,0,1);

    }

    private int solve(int []piles,int n,int i,int m){
        if(i>=n) return 0;

        if(dp[i][m]!=-1) return dp[i][m];

        int ans=0;

        for(int x=1;x<=2*m && i+x<=n;x++){
            int opp=solve(piles,n,i+x,Math.max(m,x));
            int cost=suffix[i]-opp;
            ans=Math.max(ans,cost);
        }

        return dp[i][m]=ans;
    }   
}