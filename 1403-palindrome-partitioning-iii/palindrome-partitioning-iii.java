class Solution {
    int dp[][];
    int cost[][];
    public int palindromePartition(String s, int k) {
        int n=s.length();
        dp=new int[n][k+1];
        cost=new int[n][n];

        for(int l=2;l<=n;l++){
            for(int i=0;i+l<=n;i++){
                int j=i+l-1;

                cost[i][j]=cost[i+1][j-1];

                if(s.charAt(i)!=s.charAt(j)){
                    cost[i][j]++;
                }
            }
        }

        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }

        return solve(s,n,k,0);
    }

    private int solve(String s,int n,int k,int i){
        if(k==1){
            return cost[i][n-1];
        }

        if(dp[i][k]!=-1) return dp[i][k];

        int ans=Integer.MAX_VALUE;

        for(int j=i;j+k<=n;j++){
            int c=cost[i][j]+solve(s,n,k-1,j+1);
            ans=Math.min(ans,c);
        }

        return dp[i][k]=ans;
    }
}