class Solution {
    static int dp[];
    private int helper(int idx, int nums[]){
        if(idx == 0) return nums[idx];
        if(idx < 0) return 0;
        if(dp[idx] != -1) return dp[idx];
        int pick = helper(idx - 2,nums) + nums[idx];
        int notPick = helper(idx - 1,nums);
        return dp[idx] = Math.max(pick, notPick);
    }
    public int rob(int[] nums) {
        dp = new int[nums.length];
        Arrays.fill(dp, -1);
        return helper(nums.length -1, nums);
    }
}
