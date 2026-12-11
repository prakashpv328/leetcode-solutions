class Solution {
    int ans=-1;
    public int longestCycle(int[] edges) {
        int n=edges.length;
        int vis[]=new int[n];
        int path[]=new int[n];
        int dis[]=new int[n];
        for(int i=0;i<n;i++){
            if(vis[i]!=1){
                dfs(i,0,dis,vis,path,edges);
            }
        }
        return ans;
    }

    private void dfs(int node,int step,int dis[],int []vis,int []path,int []edges){
        vis[node]=1;
        path[node]=1;
        dis[node]=step;
        int next=edges[node];

        if(next!=-1){
            if(vis[next]!=1){
                dfs(next,step+1,dis,vis,path,edges);
            }
            else if(path[next]!=0){
                int len=step-dis[next]+1;
                ans=Math.max(ans,len);
            }
        }
        path[node]=0;
    }
}