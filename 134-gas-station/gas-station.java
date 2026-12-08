class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int ans=0;
        int n=gas.length;
        int diff=0;
        int sum=0;

        for(int i=0;i<n;i++){
            sum+=gas[i]-cost[i];
        }
        if(sum<0) return -1;

        for(int i=0;i<n;i++){
            diff=diff+gas[i]-cost[i];
            if(diff<0){
                ans=i+1;
                diff=0;
            }
        }
        return ans;
    }
}