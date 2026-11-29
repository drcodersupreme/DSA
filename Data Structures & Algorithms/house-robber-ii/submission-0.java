class Solution {
    static int dp[];
    static int dp1[];
    private int helper1(int idx, int nums[]){
        if(idx < 1) return 0;
        if(dp1[idx] != -1) return dp1[idx];
        int pick = helper1(idx - 2,nums) + nums[idx];
        int notPick = helper1(idx - 1,nums);
        return dp1[idx] = Math.max(pick, notPick);
    }
    private int helper(int idx, int nums[]){
        if(idx == 0) return nums[idx];
        if(idx < 0) return 0;
        if(dp[idx] != -1) return dp[idx];
        int pick = helper(idx - 2,nums) + nums[idx];
        int notPick = helper(idx - 1,nums);
        return dp[idx] = Math.max(pick, notPick);
    }
    public int rob(int[] nums) {
        if(nums.length == 1) return nums[0];
        dp = new int[nums.length];
        Arrays.fill(dp, -1);
        dp1 = new int[nums.length];
        Arrays.fill(dp1, -1);
        int removingLast = helper(nums.length - 2, nums);
        int removingFirst = helper1(nums.length -1, nums);
        return Math.max(removingLast, removingFirst);
    }
}