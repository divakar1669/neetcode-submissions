class Solution {
    int dp[];
    int help(int i , int [] nums ){
        int n = nums.length;

        if(i>=n){
            return 0;
        }

        if(dp[i]!=-1){
            return dp[i];
        }

        int rob = nums[i] + help(i+2,nums);
        int notRob = 0 + help(i+1,nums);

        return dp[i] =  Math.max(rob,notRob);
    }
    public int rob(int[] nums) {
        int n = nums.length;
        this.dp = new int[n+1];
        Arrays.fill(dp,-1);
        return help(0,nums);
    }
}
