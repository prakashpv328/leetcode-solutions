class Solution {
    int dp[][];

    public boolean predictTheWinner(int[] nums) {
        int n = nums.length;

        dp = new int[n][n];

        for (int i = 0; i < n; i++)
            Arrays.fill(dp[i], -1);

        return solve(nums, 0, n - 1) >= 0;
    }

    public int solve(int[] nums, int i, int j) {
        if (i == j) {
            return nums[i];
        }

        if (dp[i][j] != -1)
            return dp[i][j];

        int l = nums[i] - solve(nums, i + 1, j);

        int r = nums[j] - solve(nums, i, j - 1);

        return dp[i][j] = Math.max(l, r);
    }
}