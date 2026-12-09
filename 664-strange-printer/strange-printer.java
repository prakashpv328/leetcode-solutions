class Solution {
    int dp[][];
    public int strangePrinter(String s) {
        int n=s.length();
        dp=new int[n+1][n+1];

        for(int i=0;i<=n;i++){
            Arrays.fill(dp[i],-1);
        }

        return solve(0,n-1,s);
    }

    private int solve(int i,int j,String s){
        if(i>j) return 0;

        // if(i==j) return 1;

        if(dp[i][j]!=-1) return dp[i][j];

        int ans=1+solve(i+1,j,s);

        for(int k=i+1;k<=j;k++){

            if(s.charAt(i)==s.charAt(k)){
                int cost=solve(i,k-1,s)+solve(k+1,j,s);
                ans=Math.min(ans,cost);
            }
        }

        return dp[i][j]=ans;
    }
}